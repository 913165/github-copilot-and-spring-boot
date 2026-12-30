# Section 25: Spring Boot Project with Copilot

| Lecture | Code |
|---|---|
| 1. Introduction and Plan | [PLAN.md](pet-hotel/PLAN.md) |
| 2. The Database | [V1__create_tables.sql](pet-hotel/src/main/resources/db/migration/V1__create_tables.sql), [V2__start_data.sql](pet-hotel/src/main/resources/db/migration/V2__start_data.sql), [Room.java](pet-hotel/src/main/java/com/pethotel/Room.java), [AppUser.java](pet-hotel/src/main/java/com/pethotel/AppUser.java), [Booking.java](pet-hotel/src/main/java/com/pethotel/Booking.java), [RoomRepository.java](pet-hotel/src/main/java/com/pethotel/RoomRepository.java), [AppUserRepository.java](pet-hotel/src/main/java/com/pethotel/AppUserRepository.java), [BookingRepository.java](pet-hotel/src/main/java/com/pethotel/BookingRepository.java) |
| 3. The Services | [RoomService.java](pet-hotel/src/main/java/com/pethotel/RoomService.java), [RoomView.java](pet-hotel/src/main/java/com/pethotel/RoomView.java), [BookingView.java](pet-hotel/src/main/java/com/pethotel/BookingView.java), [ClockConfig.java](pet-hotel/src/main/java/com/pethotel/ClockConfig.java), [OverlapTest.java](pet-hotel/src/test/java/com/pethotel/OverlapTest.java), [SameMomentTest.java](pet-hotel/src/test/java/com/pethotel/SameMomentTest.java), [OverlappingBookingException.java](pet-hotel/src/main/java/com/pethotel/OverlappingBookingException.java), [PastCheckInException.java](pet-hotel/src/main/java/com/pethotel/PastCheckInException.java), [SpeciesMismatchException.java](pet-hotel/src/main/java/com/pethotel/SpeciesMismatchException.java), [NewBooking.java](pet-hotel/src/main/java/com/pethotel/NewBooking.java), [RoomRepository.java](pet-hotel/src/main/java/com/pethotel/RoomRepository.java), [BookingRepository.java](pet-hotel/src/main/java/com/pethotel/BookingRepository.java), [BookingService.java](pet-hotel/src/main/java/com/pethotel/BookingService.java) |
| 4. The API | [RoomController.java](pet-hotel/src/main/java/com/pethotel/RoomController.java), [HotelErrors.java](pet-hotel/src/main/java/com/pethotel/HotelErrors.java), [NewBooking.java](pet-hotel/src/main/java/com/pethotel/NewBooking.java), [BookingController.java](pet-hotel/src/main/java/com/pethotel/BookingController.java), [BookingService.java](pet-hotel/src/main/java/com/pethotel/BookingService.java) |
| 5. Login and Roles | [SecurityConfig.java](pet-hotel/src/main/java/com/pethotel/SecurityConfig.java), [HotelUserService.java](pet-hotel/src/main/java/com/pethotel/HotelUserService.java), [NewUser.java](pet-hotel/src/main/java/com/pethotel/NewUser.java), [UserController.java](pet-hotel/src/main/java/com/pethotel/UserController.java), [UserRegistrationService.java](pet-hotel/src/main/java/com/pethotel/UserRegistrationService.java), [StaffAccount.java](pet-hotel/src/main/java/com/pethotel/StaffAccount.java), [HotelUser.java](pet-hotel/src/main/java/com/pethotel/HotelUser.java), [LoginTest.java](pet-hotel/src/test/java/com/pethotel/LoginTest.java), [application-dev.properties](pet-hotel/src/main/resources/application-dev.properties), [BookingController.java](pet-hotel/src/main/java/com/pethotel/BookingController.java), [BookingService.java](pet-hotel/src/main/java/com/pethotel/BookingService.java) |
| 6. A Simple Web Page | [index.html](pet-hotel/src/main/resources/static/index.html), [login.html](pet-hotel/src/main/resources/static/login.html), [login.js](pet-hotel/src/main/resources/static/login.js), [app.js](pet-hotel/src/main/resources/static/app.js), [style.css](pet-hotel/src/main/resources/static/style.css), [HotelUser.java](pet-hotel/src/main/java/com/pethotel/HotelUser.java), [MeController.java](pet-hotel/src/main/java/com/pethotel/MeController.java) |
| 7. Tests | [HotelTest.java](pet-hotel/src/test/java/com/pethotel/HotelTest.java) |
| 8. Docker and Going Live | [Dockerfile](pet-hotel/Dockerfile), [compose.yaml](pet-hotel/compose.yaml), [.dockerignore](pet-hotel/.dockerignore), [.env.example](pet-hotel/.env.example), [application-prod.properties](pet-hotel/src/main/resources/application-prod.properties) |
| 9. Review with Copilot | [BookingView.java](pet-hotel/src/main/java/com/pethotel/BookingView.java), [BookingService.java](pet-hotel/src/main/java/com/pethotel/BookingService.java), [BookingRepository.java](pet-hotel/src/main/java/com/pethotel/BookingRepository.java), [HotelErrors.java](pet-hotel/src/main/java/com/pethotel/HotelErrors.java), [app.js](pet-hotel/src/main/resources/static/app.js), [V3__prevent_overlapping_bookings.sql](pet-hotel/src/main/resources/db/vendor/postgresql/V3__prevent_overlapping_bookings.sql), [application-prod.properties](pet-hotel/src/main/resources/application-prod.properties) |

All prompts from the videos are in [prompts.md](prompts.md).

One project for all lectures: `pet-hotel`. You see the last version, after the review.

**On your computer.** Open `pet-hotel` in IntelliJ, and start `PetHotelApplication` with the profile `dev` (Run configuration, Active profiles). It uses H2 in the memory, so all bookings are gone when you stop it. The page is at `http://localhost:8080`. In the profile `dev`, the staff account is `staff@example.com`, and the password is in `application-dev.properties`. Use it only on your own computer.

**With Docker (lecture 8).** Run `package` first (Maven window, Lifecycle). Copy `.env.example` to `.env`, and write your own values into it. Then:

```text
docker compose up -d --build
```

The file `.env` never goes into Git. On a real server, put HTTPS in front of it: in the profile `prod`, the login cookie travels only over HTTPS.

**The older steps** from the videos are in `pet-hotel/versions`, with the number of the lecture. Copy a file over the one in the project, if you want to see the problem yourself.

- `3-with-mistakes`: the wrong comparison, and the service without the lock. Start `OverlapTest` and `SameMomentTest` with them, and they get red.
- `4-without-login`: the API of lecture 4, where the user is only a number in the address.
- `7-red-tests`: the first version of `HotelTest`, with the wrong token.
- `8-before-the-review`: the files before lecture 9.
