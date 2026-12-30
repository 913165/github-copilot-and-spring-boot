# Section 17: Building REST APIs

| Lecture | Code |
|---|---|
| 1. Introduction | [PriceReader.java](city-shop/src/main/java/com/cityshop/PriceReader.java) |
| 2. Reading Data with GET | [OldController.java](lecture-02/OldController.java), [OldProduct.java](lecture-02/OldProduct.java), [Product.java](lecture-02/Product.java), [ProductController.java](lecture-02/ProductController.java), [ProductStore.java](lecture-02/ProductStore.java) |
| 3. Path Variables and Parameters | [ProductController.java](lecture-03/ProductController.java), [ProductStore.java](lecture-03/ProductStore.java) |
| 4. Sending Data with POST | [NewProduct.java](lecture-04/NewProduct.java), [ProductController.java](lecture-04/ProductController.java), [kettle.json](lecture-04/kettle.json), [noprice.json](lecture-04/noprice.json) |
| 5. Changing and Deleting | [NewPrice.java](lecture-05/NewPrice.java), [ProductController.java](lecture-05/ProductController.java), [ProductStore.java](lecture-05/ProductStore.java), [lamp.json](lecture-05/lamp.json), [price.json](lecture-05/price.json) |
| 6. Status Codes | [ProductController.java](lecture-06/ProductController.java), [ProductStore.java](lecture-06/ProductStore.java) |
| 7. Request and Response Records | [ProductResponse.java](city-shop/src/main/java/com/cityshop/ProductResponse.java), [ProductRequest.java](city-shop/src/main/java/com/cityshop/ProductRequest.java), [ProductController.java](city-shop/src/main/java/com/cityshop/ProductController.java), [Product.java](city-shop/src/main/java/com/cityshop/Product.java) |
| 8. Checking the Input | [pom.xml](city-shop/pom.xml), [ProductRequest.java](city-shop/src/main/java/com/cityshop/ProductRequest.java), [ProductController.java](city-shop/src/main/java/com/cityshop/ProductController.java) |
| 9. Clear Error Answers | [ProductController.java](city-shop/src/main/java/com/cityshop/ProductController.java), [ProductNotFoundException.java](city-shop/src/main/java/com/cityshop/ProductNotFoundException.java), [ProductErrors.java](city-shop/src/main/java/com/cityshop/ProductErrors.java), [application.properties](city-shop/src/main/resources/application.properties) |
| 10. API Versions | [ProductController.java](city-shop/src/main/java/com/cityshop/ProductController.java), [Money.java](city-shop/src/main/java/com/cityshop/Money.java), [ProductResponse2.java](city-shop/src/main/java/com/cityshop/ProductResponse2.java), [ProductVersionController.java](city-shop/src/main/java/com/cityshop/ProductVersionController.java), [application.properties](city-shop/src/main/resources/application.properties) |
| 11. Case Study: Event Booking | [Event.java](event-booking/src/main/java/com/cityevents/Event.java), [EventResponse.java](event-booking/src/main/java/com/cityevents/EventResponse.java), [BookingRequest.java](event-booking/src/main/java/com/cityevents/BookingRequest.java), [Booking.java](event-booking/src/main/java/com/cityevents/Booking.java), [BookingException.java](event-booking/src/main/java/com/cityevents/BookingException.java), [BookingService.java](event-booking/src/main/java/com/cityevents/BookingService.java), [EventController.java](event-booking/src/main/java/com/cityevents/EventController.java), [BookingErrors.java](event-booking/src/main/java/com/cityevents/BookingErrors.java), [BookingServiceTest.java](event-booking/src/test/java/com/cityevents/BookingServiceTest.java) |

All prompts from the videos are in [prompts.md](prompts.md).

`city-shop/` is the project after the lecture about API versions. `event-booking/` is the case study. Open each of them in IntelliJ as its own project. The folders `requests/` hold the JSON files that we send with curl. Open the terminal in this folder:

```
curl.exe -i -X POST -H "Content-Type: application/json" --data-binary "@sofa.json" http://localhost:8080/products
```

The folders `lecture-02` to `lecture-06` hold the classes at the end of that lecture, because we rebuild the same classes step by step. To try them, copy them into a project like `city-shop` from section 15, into the package `com.cityshop`.
