# Prompts of section 15: Spring Boot Basics

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
I know Java: classes, collections, streams, threads, tests. Today I start with Spring Boot. Which of these will I use again, and where? A table with 4 rows: I know, in Spring Boot.
```

## 2. What Is Spring Boot

```text
Create PlainServer without any framework, only with the JDK: a com.sun.net.httpserver.HttpServer on port 8080, the address /hello answers Welcome to City Shop. Print Server is ready.
```

```text
What does Spring Boot decide for me in a small web project, and how can I change it? A table with 4 rows: Spring Boot decides, I change it with.
```

## 3. Creating Your First Project

```text
What is each file of a new Spring Boot project for, and will I change it often? A table: file, what is it for, change it? The files are CityShopApplication.java, application.properties, pom.xml, CityShopApplicationTests.java, mvnw.
```

## 4. Creating a Project with Copilot

```text
Create and open a Spring Boot Maven project named sample-002 with Java 25 and Spring Data JPA. Include H2 for an in-memory database.
```

```text
Create and open a Spring Boot Maven project named my-shop with Java 25 and Spring Web. Use Spring Boot 4.2.1. Create it in C:\Projects, not inside of the open project. Run the test, and tell me if it fails.
```

## 5. Your First Web Page

```text
Create HelloController: the address /hello returns the text Welcome to City Shop.
```

```text
Add a second address to HelloController: /team returns the text Priya and George work today.
```

```text
Create src/main/resources/static/index.html for City Shop: a heading, one sentence, and a link to /hello. Maximum 18 lines, with a little bit of style.
```

```text
My new controller gives 404 Not Found, but the program starts without an error. Give me only the 4 most likely reasons. A table: reason, how I check it.
```

## 6. Starters and Project Files

```text
Why has the dependency spring-boot-starter-webmvc in my pom.xml no version? One short sentence.
```

```text
Create a record Product with name and price as int, and ProductController: the address /products returns a List with a Lamp for 1200 and a Chair for 3400.
```

```text
What does spring-boot-starter-webmvc bring into my project? A table with 5 rows: library, its job.
```

## 7. How Spring Boot Starts

```text
Explain the three annotations inside of @SpringBootApplication, one short sentence for each.
```

```text
Create src/main/resources/banner.txt: the words CITY SHOP in big letters made of # signs, maximum 6 lines, and below it the line Spring Boot with the version placeholder.
```

```text
This is my log: Web server failed to start. Port 8080 was already in use. Action: Identify and stop the process that's listening on port 8080 or configure this application to listen on another port. Tell me in three short lines: what happened, the most likely reason for a beginner, and what I do first.
```

## 8. Application Settings

```text
Create a record ShopInfo with name, city and maxItems as int, and InfoController: the address /info returns it. The values come from application.properties with @Value and constructor parameters: shop.name, shop.city and shop.max-items with the default 10. Show me the lines for application.properties too: City Shop, Pune.
```

```text
Show my settings as application.yaml: server.port 9090, shop.name City Shop, shop.city Pune, shop.max-items 25.
```

```text
Give me 5 useful settings for application.properties in Spring Boot 4.2 for a beginner, with the standard value. Only settings that really exist. A table: setting, standard value.
```

## 9. Case Study: Shop Hours

```text
Now the shop hours. Create a record ShopStatus with boolean open and String message. Create ShopHours, a class with a static method status(LocalTime now, LocalTime opens, LocalTime closes) that returns a ShopStatus: open from the opening time, closed from the closing time. The message is Open until 18:00 or We open at 09:00. Create HoursController: the address /status uses LocalTime.now() and the settings shop.opens=09:00 and shop.closes=18:00 with @Value and constructor parameters.
```

```text
Create ShopHoursTest with JUnit and one parameterized test: 08:59 closed, 09:00 open, 17:59 open, 18:00 closed.
```

```text
Change index.html: it calls /status with fetch and shows the message in green when the shop is open, and in red when it is closed. Maximum 30 lines.
```

```text
What does real life know about shop hours that my program does not know? Only 4 points, one very short line for each.
```
