package com.pethotel;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import jakarta.persistence.EntityManager;
import jakarta.servlet.http.Cookie;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.security.test.web.servlet.request
    .SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request
    .MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request
    .MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request
    .MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result
    .MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result
    .MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:hoteltest;DB_CLOSE_DELAY=-1",
    "spring.datasource.username=sa",
    "spring.datasource.password=",
    "spring.flyway.enabled=true",
    "spring.jpa.hibernate.ddl-auto=validate",
    "hotel.staff.email=staff@example.com",
    "hotel.staff.password=staff-password"
})
@AutoConfigureMockMvc
@Transactional
@Import(HotelTest.TestClock.class)
class HotelTest {
    @Autowired private MockMvc mvc;
    @Autowired private AppUserRepository users;
    @Autowired private RoomRepository rooms;
    @Autowired private BookingRepository bookings;
    @Autowired private JdbcTemplate jdbc;
    @Autowired private EntityManager entities;

    private AppUser emma;
    private AppUser jack;
    private Room room;

    @BeforeEach
    void setUp() {
        emma = users.saveAndFlush(new AppUser(
            "Emma", "emma@example.com", "555-0101", "hash", Role.CUSTOMER
        ));
        jack = users.saveAndFlush(new AppUser(
            "Jack", "jack@example.com", "555-0102", "hash", Role.CUSTOMER
        ));
        room = rooms.saveAndFlush(new Room("Test room", Species.DOG, 900));
    }

    @Test
    void a_customer_cannot_see_or_cancel_another_customers_booking()
        throws Exception {
        long id = book(emma);
        list(jack).andExpect(jsonPath("$", hasSize(0)));
        cancel(jack, id).andExpect(status().isNotFound());
        list(emma).andExpect(jsonPath("$[0].status").value("BOOKED"));
        AppUser staff = users.findByEmail("staff@example.com").orElseThrow();
        list(staff).andExpect(jsonPath("$", hasSize(1)));
        cancel(staff, id).andExpect(status().isNoContent());
    }

    @Test
    void anonymous_users_cannot_access_the_api() throws Exception {
        mvc.perform(get("/api/me")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/bookings")).andExpect(status().isUnauthorized());
        mvc.perform(post("/api/bookings")
            .cookie(new Cookie("XSRF-TOKEN", "test-token"))
            .header("X-XSRF-TOKEN", "test-token")
            .contentType(MediaType.APPLICATION_JSON).content("{}"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void wrong_species_and_invalid_dates_are_rejected() throws Exception {
        create(emma, "CAT", "2027-01-03", "2027-01-05")
            .andExpect(status().isBadRequest());
        create(emma, "DOG", "2026-12-31", "2027-01-02")
            .andExpect(status().isBadRequest());
        create(emma, "DOG", "2027-01-03", "2027-01-03")
            .andExpect(status().isBadRequest());
    }

    @Test
    void a_booking_keeps_its_price_when_the_room_price_changes()
        throws Exception {
        book(emma);
        entities.flush();
        jdbc.update("update room set nightly_price_rupees = ? where id = ?",
            1200, room.getId());
        entities.clear();
        list(emma).andExpect(jsonPath("$[0].nightlyPriceRupees").value(900))
            .andExpect(jsonPath("$[0].total").value(1800));
    }

    @Test
    void cancelling_a_booking_makes_the_room_available_again() throws Exception {
        long id = book(emma);
        cancel(emma, id).andExpect(status().isNoContent());
        freeRooms().andExpect(jsonPath("$[*].id", hasItem(room.getId().intValue())));
        create(jack, "DOG", "2027-01-03", "2027-01-05")
            .andExpect(status().isCreated());
    }

    private long book(AppUser owner) throws Exception {
        create(owner, "DOG", "2027-01-03", "2027-01-05")
            .andExpect(status().isCreated());
        return bookings.findByAppUser_Id(owner.getId()).getFirst().getId();
    }

    private ResultActions create(
        AppUser owner, String species, String checkIn, String checkOut
    ) throws Exception {
        String body = """
            {"roomId":%d,"species":"%s","petName":"Max",
             "checkIn":"%s","checkOut":"%s"}
            """.formatted(room.getId(), species, checkIn, checkOut);
        return mvc.perform(post("/api/bookings")
            .with(user(new HotelUser(owner)))
            .cookie(new Cookie("XSRF-TOKEN", "test-token"))
            .header("X-XSRF-TOKEN", "test-token")
            .contentType(MediaType.APPLICATION_JSON).content(body));
    }

    private ResultActions list(AppUser owner) throws Exception {
        return mvc.perform(get("/api/bookings")
            .with(user(new HotelUser(owner))));
    }

    private ResultActions cancel(AppUser owner, long id) throws Exception {
        return mvc.perform(delete("/api/bookings/{id}", id)
            .with(user(new HotelUser(owner)))
            .cookie(new Cookie("XSRF-TOKEN", "test-token"))
            .header("X-XSRF-TOKEN", "test-token"));
    }

    private ResultActions freeRooms() throws Exception {
        return mvc.perform(get("/api/rooms")
            .with(user(new HotelUser(emma)))
            .param("species", "DOG")
            .param("checkIn", "2027-01-03")
            .param("checkOut", "2027-01-05"));
    }

    @TestConfiguration
    static class TestClock {
        @Bean
        @Primary
        Clock fixedClock() {
            return Clock.fixed(
                Instant.parse("2027-01-01T00:00:00Z"), ZoneOffset.UTC
            );
        }
    }
}
