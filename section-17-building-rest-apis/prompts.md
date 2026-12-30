# Prompts of section 17: Building REST APIs

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create PriceReader, a normal Java program without Spring. It reads http://localhost:8080/products with the HttpClient of Java, and prints the status code and the text.
```

```text
I want an API for the products of City Shop: read all, read one, create, change, and delete. No code yet. Give me a table with 5 rows: method, address, what it does in maximum 4 words.
```

## 2. Reading Data with GET

```text
Create the record Product with id, name and price. Create ProductStore, a component that keeps the products in a ConcurrentSkipListMap with the id as the key, and the next id in an AtomicInteger. It has the methods add(name, price), all() and find(id), and starts with Lamp 1200, Chair 3400 and Mug 250. Create ProductController: /products returns all products, /products/cheapest returns the cheapest one, and /products/prices returns a map with name and price.
```

```text
My API returned {}. I expected {"name":"Sofa","price":18000}. The class: public class OldProduct { private String name = "Sofa"; private int price = 18000; }. Tell me in two short lines: why, and how do I fix it?
```

## 3. Path Variables and Parameters

```text
Add two addresses to ProductController. /products/{id} returns one product. /products/search returns the products whose name contains word, and whose price is at most max. word is required, max is optional with the default 10000. Upper and lower case do not matter. Put the search into ProductStore.
```

```text
Path or parameter? A table with 5 rows: what I want, path or parameter, the address. My cases: product 7, all products under 500 rupees, page 3 of the list, the reviews of product 7, products sorted by price.
```

## 4. Sending Data with POST

```text
Add a POST method to ProductController: /products takes a NewProduct as JSON, a record with name and price, saves it in the store, and returns the new product with its id.
```

```text
Now I want to try the POST method. Give me the file kettle.json with a kettle for 900 rupees, and the curl.exe command for the terminal in Windows (PowerShell) that sends this file to http://localhost:8080/products. It should show the status code and the headers too.
```

## 5. Changing and Deleting

```text
Add to ProductController: PUT /products/{id} replaces the name and the price of a product, PATCH /products/{id}/price changes only the price and takes the record NewPrice, and DELETE /products/{id} deletes the product. Add the methods replace(id, name, price) and delete(id) to ProductStore. If the product does not exist, replace returns null.
```

```text
What happens, if my app sends the same request two times? A table with 4 rows for GET, POST, PUT and DELETE: method, after the second time, dangerous yes or no. Maximum 5 words per cell.
```

## 6. Status Codes

```text
Change ProductController to clear status codes with ResponseEntity: 404 if a product does not exist (GET one, PUT, PATCH and DELETE), 201 with the Location header after POST, and 204 after DELETE. delete(id) in ProductStore returns true, if there was a product.
```

```text
Which of these answers of my API have a wrong status code? A table: situation, my code, better code. 1. product created: 200. 2. the product does not exist: 200 with the text error. 3. the name is missing in the request: 500. 4. product deleted, empty answer: 204.
```

## 7. Request and Response Records

```text
Product has a new field now, purchasePrice: what the shop paid. Nobody outside may see it. Create the record ProductResponse with id, name and price, and a static method from(Product product). Create the record ProductRequest with name, price and purchasePrice. Change ProductController: read all, read one, create, and replace. It takes only ProductRequest, and returns only ProductResponse.
```

```text
You are a curious competitor of my shop. What does this answer of my API tell you? Three short lines. {"id":1041,"name":"Lamp","price":1200, "purchasePrice":700, "supplier":"Lightning Ltd"}
```

## 8. Checking the Input

```text
Check the input of ProductRequest with the validation of Spring: name is not blank and has at most 40 characters, price is from 1 to 100000, purchasePrice is not negative. Write a message in simple English for every rule. Show me ProductRequest, ProductController, and the dependency for the pom.xml.
```

```text
Attack my API. Give me 6 bad inputs for name and price that a careful tester would send. A table: input, why it is dangerous. Maximum 5 words per cell.
```

## 9. Clear Error Answers

```text
Create ProductNotFoundException, a RuntimeException with the id. Create ProductErrors with @RestControllerAdvice: a wrong input gives status 400 and a ProblemDetail with the title Please check your input, and a property errors, a map with field and message. A ProductNotFoundException gives status 404 and a ProblemDetail with a clear sentence. Change ProductController, it throws the exception now if a product does not exist.
```

```text
My customers read these error messages: 1. Validation failed for object productRequest. 2. NullPointerException. 3. 404. Rewrite them for a person who only wants to buy a lamp. One short sentence each, it says what to do next.
```

## 10. API Versions

```text
My API gets a second version. Use the new API versioning of Spring Boot 4 (attribute version in @GetMapping). GET /products/{id} in version 1 returns ProductResponse as before. In version 2, price is an object: create the record Money with amount and currency, and the record ProductResponse2 with id, name and Money price, and a static method from(Product). The version comes in the header API-Version, the default is 1. Create a new controller ProductVersionController with only these two methods, and give me the lines for application.properties.
```

```text
Which of these changes break the apps of my customers? A table with 5 rows: change, breaks yes or no, why in maximum 5 words. 1. a new field in the answer. 2. price is an object now. 3. name is called title now. 4. a new optional parameter. 5. a new required field in the request.
```

## 11. Case Study: Event Booking

```text
I want an API for booking places at events. A visitor reads the events with the free places, reads one event, books places, reads his booking, and cancels it. No code yet. A table: method, address, good status code, and what can go wrong with its status code.
```

```text
Create the code for this plan. Records: Event, EventResponse with the free places, BookingRequest with name (not blank) and places (1 to 6), and Booking. BookingException with an HttpStatus and a message. BookingService with two maps in memory: Cooking Evening with 30 places and Night Walk with 12. If there are not enough free places, it throws CONFLICT and tells how many are free. Unknown events and bookings give NOT_FOUND. EventController with the 5 addresses. BookingErrors returns ProblemDetail for the BookingException and for a wrong input.
```

```text
Create BookingServiceTest with JUnit and without Spring: 100 visitors book one place each at the event 1 with 30 places, in virtual threads. Count the good bookings with an AtomicInteger, and catch the BookingException. Check: 30 good bookings, and 0 places are free.
```

```text
Two visitors want the last place at the same moment, and book() is not synchronized. Show me in a table with 4 rows what happens: step, Anil, Emma. Maximum 4 words per cell.
```
