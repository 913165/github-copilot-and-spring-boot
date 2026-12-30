# Prompts of section 23: Going Live

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Class PriceList with the method List<String> lines(). The file prices.csv lies in src/main/resources, and it must also work, when the program is one jar file on another computer. Constructor injection.
```

```text
My Spring Boot 4.2 project city-shop runs on my Windows computer. Tomorrow it goes live on another computer. What of this works only on my computer? 1) PriceList reads Path.of("C:/Projects/city-shop/prices.csv"). 2) server.port=8080. 3) spring.datasource.url=jdbc:h2:file:./data/shop. 4) System.out.println("new order"). 5) the password of the mail account stands in application.properties. 6) I start it with the green triangle in IntelliJ. Table: what, problem on the other computer, repair.
```

## 2. Logging

```text
Change System.out.println to real logging with SLF4J: INFO for a new order, WARN if only 3 or less pieces are left, ERROR with the exception, if the stock system itself is broken (IllegalStateException), and DEBUG for details. Never log the name or the email of the customer. DEBUG only for com.cityshop, and a log file logs/city-shop.log, at most 10 MB for each file, keep 14 days.
```

```text
It is three o’clock in the night, the shop has a problem, and I have only the log of this OrderService. Which questions can I answer with it, and which not? Table with 6 rows: my question at 3 a.m., can the log answer it (yes or no), what is missing.
```

## 3. Health and Metrics

```text
Add health and metrics to this shop with Spring Boot Actuator (Spring Boot 4.2, please use the right packages). MailServerHealth: a health check for the mail server, it asks MailServer.isOnline(), and shows the detail host. OrderMetrics: a counter shop.orders with the tag product, and a counter shop.orders.refused. Only health and metrics are open, health shows details, and the probes for liveness and readiness are on.
```

```text
My boss does not understand technology. She wants only three numbers of the shop on her screen, every morning. Which three metrics do you take? Table with 3 rows: number, what it tells her, when she should call me.
```

## 4. API Documentation

```text
Add documentation, so that another developer can use it without asking me: one short sentence for each endpoint, all answers with their numbers, and an example for each field of NewOrder. And a class ApiInfo with the title City Shop, version 1.0.
```

```text
Now you are a new developer in another company. You can’t ask anybody, and you can’t see my code. You have only the API documentation of this OrderController. You have to order 5 lamps with it. Which questions are still open for you? Table with 5 rows: my question, what goes wrong if I guess, the missing sentence.
```

## 5. Secrets and Settings

```text
The same jar file runs on my computer (profile dev) and on the live server (profile prod). Dev: H2 file database, mail host localhost, DEBUG. Prod: the address, the user and the password of a PostgreSQL database, the mail host and the mail key come from environment variables. MailSettings: host and key must not be empty, maxPerHour from 1 to 1000, and if something is missing, the program must not start. If nobody gives a profile, it is dev.
```

```text
Table for the settings of this program: spring.datasource.url, spring.datasource.password, shop.mail.host, shop.mail.key, shop.mail.max-per-hour, server.port. Columns: setting, my computer, live server, may it be in Git (yes or no), if it is missing on the live server. Never write real values for secrets, only from where they come.
```

## 6. Packing the App with Docker

```text
Write a Dockerfile and a .dockerignore for this program. Maven has already made target/city-shop.jar. Java 25, images eclipse-temurin:25-jdk for unpacking the jar into layers (jarmode tools), and eclipse-temurin:25-jre for running it. The libraries must stay in the cache, if I only change one of my classes. The program must not run as root. Port 8080.
```

```text
I change only one line in OrderService, build the jar again, and then the image again. Go through this Dockerfile line by line: which line comes from the cache, and which line runs again? Table: line of the Dockerfile (short), cache or runs again, reason.
```

## 7. Docker Compose

```text
Write a compose.yaml with two services: shop (built from this Dockerfile, profile prod, port 8080) and db (postgres:18). The database keeps its data in a volume, also after docker compose down. The shop starts only, when the database is really ready. The database is not open to the outside. The passwords come from a file .env, which is not in Git. If a password is missing, compose must stop with a clear message.
```

```text
Look at this compose.yaml again. Who talks to whom, and with which address and port? Table with 4 rows: my browser to the shop, the shop to the database, my computer to the database, the shop to itself. And below one sentence: what happens, if somebody writes localhost instead of db in DB_URL?
```

## 8. Builds with GitHub Actions

```text
Write .github/workflows/build.yml for this project on GitHub Actions. For each push and each pull request to main: Java 25 (Temurin), run all tests with ./mvnw verify, and keep the Maven libraries in the cache. Only after a push to main, and only if the tests are green: build the Docker image and push it to ghcr.io with the tags latest and the commit id. Use the GITHUB_TOKEN with the smallest permissions. Stop a job after 10 minutes. Look up the newest major versions of the actions, and use them.
```

```text
The step ./mvnw verify is red on GitHub Actions, but yesterday it was green. This is the end of the log: OrderServiceTest.keepsThePieces: expected: 5 but was: 1. 2 tests, 1 failed. The last commit changed one line in OrderService: from new Order(number, order.product(), order.pieces()) to new Order(number, order.product(), 1). Answer with three lines: what is broken, is the test wrong or the program, the smallest repair.
```

## 9. Putting the App on the Cloud

```text
I want to put this Docker image on the internet, for a small practice project, without paying, if possible without a credit card. Compare Render, Google Cloud Run and Fly.io. Look at their own price pages today, don’t use your memory. Table: platform, free part, credit card needed, what happens if nobody visits, date of the source. If you can’t find something, write not found.
```

```text
The program goes to a cloud: the platform tells the port with the environment variable PORT, on my computer it stays 8080. And the platform gives the container only 512 MB memory and 0.1 of a processor. Show me the smallest change of my Dockerfile that makes the start faster with the AOT cache of Java 25 (training run while building the image, profile dev, spring.context.exit=onRefresh).
```
