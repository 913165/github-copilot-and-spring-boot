# Prompts of section 25: Spring Boot Project with Copilot

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction and Plan

```text
I want to build an app for a small pet hotel. Today they use a paper calendar, and last week two dogs had the same room. Don’t write any code and don’t make a plan yet. First ask me the five questions whose answers change the project the most.
```

```text
1) One room, one pet. 2) Whole days, an arrival day and a leaving day. When one pet leaves, the next one can arrive on the same day. 3) Dogs and cats, only sleeping over. Some rooms are for dogs, some are for cats. 4) Customers book on the web page and see only their own bookings. The staff sees everything. 5) Block it. Never two pets in one room, not even for the staff.
```

```text
The owner has a long wish list: online payment, e-mails, photos of the pets, a waiting list, prices per season, a phone app, and invoices. I have one week. What can we leave out of version 1? Table with 7 rows: wish, version 1 (yes or no), what we do instead.
```

```text
Good, but no e-mails in version 1, the page shows the booking. The price is the price per night of the room, in whole rupees. Now write the plan as PLAN.md, at most 28 short lines: what the app does, what it does not do, the three tables with their columns, and the steps: database, services, API, login, web page, tests, Docker. For each step, how I see that it is finished. Spring Boot 4.2, Java 25, JPA, Flyway, H2 on my computer and PostgreSQL on the server, Spring Security, plain HTML and JavaScript.
```

## 2. The Database

```text
Step 1, the database. Write V1__create_tables.sql for Flyway. It must run on H2 and on PostgreSQL. Leave out the column active. The database itself must refuse nonsense: a species other than DOG or CAT, a price of 0, a stay without a night, two users with the same email, a role other than CUSTOMER or STAFF, a status other than BOOKED or CANCELLED. Add an index that helps to find the bookings of one room. And V2__start_data.sql with four rooms: Sunny DOG 900, Garden DOG 1200, Quiet CAT 700, Window CAT 800.
```

```text
Before we go on: the owner will ask these five questions. 1) Which dog rooms are free from 3 to 5 January? 2) What did Emma pay last March, when the room is more expensive today? 3) Which pets arrive tomorrow? 4) A dog is ill: which phone number do I call? 5) How full were we in December? Can these tables answer them? Table: question, yes or no, what is missing. Don’t change anything yet.
```

```text
You are right about price and phone. Nothing is live yet, so change V1 and don’t write a V3: booking keeps the nightly price of the day of the booking, app_user gets a phone number. Then the entities Room, AppUser and Booking, their enums and repositories. Rules: getters only, no setters, relations are lazy. Booking takes its price from the room in the constructor, and it has nights(), total() and cancel().
```

## 3. The Services

```text
Step 2, the services. RoomService with freeRooms, the cheapest first. BookingService with book, cancel, bookingsOf and allBookings. book refuses with own exceptions: room not found, a species that doesn’t fit to the room, a check-in in the past (use an injected Clock), a check-out that is not after the check-in, and an overlapping stay that is BOOKED. Two customers who click at the same moment must never get the same room: lock the room row. The answers are records, entities never leave the services.
```

```text
I want to be sure about the overlap. Write a second, very simple solution in a test: a set with every single night that is taken, no comparing of dates. Then compare it with BookingService.book for every pair of stays inside of six days, and say in the assertion message which pair is different. Class OverlapTest. And a second class SameMomentTest: 20 customers book the same room for the same days at the same moment, exactly one gets it.
```

## 4. The API

```text
Step 3, the API. Here is a phone call with the hotel. Emma: Do you have a room for my dog from 3 to 5 January? Hotel: Yes, two rooms. Emma: Then I take the cheaper one, for Max. Hotel: Done, that is 1800 rupees. Emma: Wait, what did I book for February? Hotel: One night for Max. Emma: Please cancel that one. Which addresses does our API need for this call? Table: sentence, method and address, answer code. No code yet.
```

```text
Yes, build it: RoomController and BookingController, thin. There is no login yet, so the user comes as request parameter userId for now, the login replaces it later. NewBooking gets validation annotations. HotelErrors answers with ProblemDetail: not found 404, overlapping stay 409, the wrong species, the past and a stay without a night 400, and for invalid fields 400 with the names of the fields. And DemoUsers creates Emma, Jack and Grace if the table is empty.
```

## 5. Login and Roles

```text
Step 4, login and roles, Spring Security 7. Everybody may open /login.html, the css and js files and POST /api/users. Everything else needs a login. An address under /api answers 401 instead of a redirect. csrf with spa(), BCrypt. The parameter userId disappears everywhere: the controllers take @AuthenticationPrincipal HotelUser. A customer sees and cancels only the own bookings, another booking is 404. The staff sees and cancels all. The registration always makes a CUSTOMER, nobody can choose the role. StaffAccount creates one STAFF user from hotel.staff.email and hotel.staff.password.
```

```text
One more small test class for the login, LoginTest. Four tests, names like sentences: a wrong password doesn’t get in, a new customer registers and logs in with the real password, somebody who sends role STAFF in the registration still becomes a CUSTOMER, and a post without the csrf token is refused.
```

```text
Imagine tomorrow there is a third role, CLEANER: she sees which rooms change today, but no prices and no phone numbers. How many places of this project must I change? Table: file, what changes, what happens if I forget it. No code.
```

## 6. A Simple Web Page

```text
Step 5, the web page. I have drawn it with my keyboard, please build exactly this: [ Pet Hotel ---- Hello Emma (Log out) ] [ (Dog|Cat) from [date] to [date] (Show free rooms) ] [ Sunny 900 a night pet name [____] (Book) ] [ My bookings: Sunny | Max | 3 Jan to 5 Jan | 2 nights | 1800 | (Cancel) ]. No framework, no library. Errors from our API appear in one red line, with the text from detail. The csrf token comes from the cookie and goes back as header. Texts from users must never be written with innerHTML. For the staff, My bookings shows all bookings with the name of the owner.
```

```text
Everything works, but the page looks like a tax form. Make it friendly and calm: soft green, white cards with round corners, clear buttons, bigger text, good to read on a phone. Change only style.css, not one letter in the HTML or JavaScript files. No pictures, no fonts from the internet, at most 90 lines.
```

## 7. Tests

```text
Step 6, the tests. OverlapTest and SameMomentTest exist already. I have time for only five more tests. Which five protect the hotel the most? Table with 5 rows, the most important first: test, the damage if it is missing. No code.
```

```text
Good. Write these five as short test methods in one class HotelTest: @SpringBootTest, @AutoConfigureMockMvc, @Transactional, a fixed Clock on 1 January 2027. Go through the real addresses with MockMvc, log in with user(new HotelUser(...)) and csrf(). Method names read like a sentence. A few small helper methods, so that every test has at most 12 lines.
```

```text
HotelTest: one test is green, four are red. Status expected:<201> but was:<403>. The web page works in the browser. Is the mistake in the program or in the test? One or two sentences, and the smallest change as one line.
```

## 8. Docker and Going Live

```text
Step 7, Docker. A Dockerfile for target/pet-hotel.jar with Java 25: extract the layers in a first step, run as an own user without root rights. compose.yaml with the app and PostgreSQL 18: the app waits until the database is healthy, the data survives in a volume, both start again after a restart of the server, only the app has a port to the outside. Profile prod. DB_PASSWORD, HOTEL_STAFF_EMAIL and HOTEL_STAFF_PASSWORD come from .env, and compose stops with a clear message if one is missing.
```

```text
It is Friday, version 2 is live with a new Flyway file V3, and nobody can book any more. How do I go back to version 1? And what must I do before the update, so that this is possible? Table with at most 6 rows: when, what, why.
```

## 9. Review with Copilot

```text
The last step, the review. Forget that you wrote this code. You get the whole project tomorrow from a stranger, and you are responsible for it for one year. Which six things hurt you first, and when? Only real problems that you can show in this code, no style, no missing wishes from the list. Table, the worst first: problem, file, when it hurts, how I can prove it.
```

```text
Good review. Repair three of them, as small as possible. 1) The staff sees the phone number of the owner in the bookings and on the page, a customer gets null there. 2) No free room: the page says Fully booked for these days. 3) PostgreSQL itself refuses two BOOKED stays in one room with overlapping days: V3 as an exclusion constraint, only for PostgreSQL. And one thing that you have not seen: the list of all bookings asks the database again for every room and every owner, repair it in BookingRepository with @EntityGraph.
```
