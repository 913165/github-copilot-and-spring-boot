# Prompts of section 22: Background Work and Speed

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
A shop where one order does everything at once, one job after another in the thread of the request: StockService.reserve (1 second), InvoiceService.create (2 seconds), MailService.send (3 seconds). OrderController has POST /orders. A small class Show prints the time, the name of the thread and a text; all services use it.
```

```text
These are the measured times of one order from my log: 21:49:25 stock reserved (1 second), 21:49:27 invoice created (2 seconds), 21:49:30 mail sent (3 seconds). The customer waits 6 seconds. Table: job, seconds, must the customer wait, reason. Then one line: how long does the customer wait after that?
```

## 2. Async Methods

```text
The customer should not wait for the invoice and the mail any more. Use @Async. The threads have the name shop-, 4 threads, at most 100 waiting jobs, and at shutdown the program waits up to 20 seconds for running jobs.
```

```text
MailService.send throws an exception for the customer Lucas, because he has no mail address. Where does the error go? Table with 4 rows: the customer Lucas, the class OrderService, the log, the person in our office. Columns: who, what do they see. Then one line: what should I change first?
```

```text
A product page needs three facts: price (1 second), stock (2 seconds) and stars (1.5 seconds). ProductFacts has three methods with @Async and CompletableFuture. ProductPageController, GET /page/{id}, starts all three at the same time and answers with a record ProductPage, when all are ready.
```

## 3. Scheduled Jobs

```text
Three scheduled jobs: OrderWatcher looks for new orders every 2 seconds. CartCleaner starts 5 seconds after the end of its last run and works for 7 seconds. MorningReport runs from Monday to Friday at 7:00 in the time zone of Mumbai. The times of the first two come from application.properties.
```

```text
Read this line like a person who has never seen it: @Scheduled(cron = "0 0 7 * * MON-FRI", zone = "Asia/Kolkata"). Say in one simple English sentence, when it runs. Then a table with these situations: 1 January is a Friday; the program is off at 7:00; the program runs on two servers; the server is in London.
```

## 4. Virtual Threads in Spring Boot

```text
InvoiceController with GET /invoice waits 1 second and answers with the text ready. And a small plain Java program LoadTest: it sends N requests at the same moment with HttpClient and virtual threads, default 1000 to http://localhost:8080/invoice. At the end: how many 200, how many others, the slowest answer, the whole time.
```

```text
My measurement with LoadTest, 1000 requests to /invoice: all 200, slowest answer 5.2 s, whole time 5.4 s. Tomcat with its default settings. Why is it about 5 seconds and not 1? Then the smallest change that can help. Do not promise me any numbers. Instead give me the command, with which I can prove that it helped.
```

```text
GET /report calls the database, each query needs 1 second. 400 requests at the same moment: 310 answers are 200, 90 are errors. The log says: HikariPool-1 - Connection is not available (total=10, active=10, idle=0, waiting=89). Use @ConcurrencyLimit from Spring Framework 7, so that at most 10 requests work with the database, and the others wait before the door.
```

## 5. Caching

```text
Add caching with the Spring annotations: the second question for the same product must be fast, and after changePrice nobody may see the old price. Use Caffeine: at most 500 products, each for at most 10 seconds.
```

```text
Which data of my shop can I cache? Imagine that the answer is one hour old. Who gets hurt? Table: product photo, opening hours, price on the product page, price at the payment, pieces in stock for the last chair. Columns: data, who gets hurt, cache it (yes, short, no).
```

## 6. Events Between Classes

```text
OrderService.place saves the order, and today it also calls MailService, PointsService and StockService directly. Change it with application events: a record OrderPlaced. OrderService only saves and publishes the event, and the three services listen to it and print one line. Points: 1 point for each 100 of the price.
```

```text
One more listener: GiftService puts a small gift into the parcel, if the price is 2000 or more. Do not change OrderService.
```

```text
In OrderService I can’t see any more, what happens after an order. Draw me a small map as plain text: first the event OrderPlaced and who publishes it, then below it with arrows each class that listens, and what it does. Then one line: what happens to the others, if PointsService throws an error?
```

## 7. Messages with Kafka

```text
The program city-shop sends OrderPlaced(int number, String customer, String product) as JSON to the Kafka topic orders. Write the second program city-mail, package com.citymail, port 8081, with its own record OrderPlaced and a MailListener for the group mail, which prints: mail to Clara: your Lamp is on the way. The programs must not share classes.
```

```text
The listener throws an exception, if a customer has no address. I want: after 1 second try again, at most 2 more times, then put the message into the topic orders-dlt and go on with the next order. A second listener reads orders-dlt with the group mail-problems, and prints: PLEASE LOOK: no mail for order 4. One class ErrorConfig.
```

```text
city-shop sends OrderPlaced to the topic orders, city-mail reads it with the group mail. Give me three ways how a message can get lost, and two ways how the same mail is sent two times. Table with the columns: what happens, result (lost or twice), protection.
```

## 8. Case Study: Order Emails

```text
An online shop must never lose an order mail, also if the program stops in the middle. OrderService.place saves the order and, in the same transaction, an OrderMail (status WAITING, SENT or FAILED, attempts, nextTry). MailJob looks every 2 seconds for at most 20 waiting mails and sends them with an interface MailSender. If it fails, the next try after 5, 10, 20 seconds, and after 4 attempts FAILED. One bad mail must not stop the others.
```

```text
It is Monday morning, and I open the office. I have only the H2 console and five minutes. Give me one SQL query for the table ORDER_MAIL, that shows me only the trouble: failed mails, and mails that are waiting since more than one try. The worst first. Then tell me in one sentence, what I should do with a mail that is FAILED because of a wrong address.
```
