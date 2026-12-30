# Section 22: Background Work and Speed

| Lecture | Code |
|---|---|
| 1. Introduction | [Show.java](city-shop-async/src/main/java/com/cityshop/Show.java), [OrderService.java](city-shop-async/src/main/java/com/cityshop/OrderService.java), [MailService.java](city-shop-async/src/main/java/com/cityshop/MailService.java), [StockService.java](city-shop-async/src/main/java/com/cityshop/StockService.java), [InvoiceService.java](city-shop-async/src/main/java/com/cityshop/InvoiceService.java), [OrderController.java](city-shop-async/src/main/java/com/cityshop/OrderController.java), [NewOrder.java](city-shop-async/src/main/java/com/cityshop/NewOrder.java), [Order.java](city-shop-async/src/main/java/com/cityshop/Order.java) |
| 2. Async Methods | [CityShopApplication.java](city-shop-async/src/main/java/com/cityshop/CityShopApplication.java), [InvoiceService.java](city-shop-async/src/main/java/com/cityshop/InvoiceService.java), [MailService.java](city-shop-async/src/main/java/com/cityshop/MailService.java), [application.properties](city-shop-async/src/main/resources/application.properties), [ProductPage.java](city-shop-async/src/main/java/com/cityshop/ProductPage.java), [ProductFacts.java](city-shop-async/src/main/java/com/cityshop/ProductFacts.java), [ProductPageController.java](city-shop-async/src/main/java/com/cityshop/ProductPageController.java) |
| 3. Scheduled Jobs | [CityShopApplication.java](city-shop-jobs/src/main/java/com/cityshop/CityShopApplication.java), [application.properties](city-shop-jobs/src/main/resources/application.properties), [OrderWatcher.java](city-shop-jobs/src/main/java/com/cityshop/OrderWatcher.java), [CartCleaner.java](city-shop-jobs/src/main/java/com/cityshop/CartCleaner.java), [MorningReport.java](city-shop-jobs/src/main/java/com/cityshop/MorningReport.java), [NextTimes.java](city-shop-jobs/src/main/java/com/cityshop/NextTimes.java) |
| 4. Virtual Threads in Spring Boot | [application.properties](city-shop-load/src/main/resources/application.properties), [CityShopApplication.java](city-shop-load/src/main/java/com/cityshop/CityShopApplication.java), [ReportController.java](city-shop-load/src/main/java/com/cityshop/ReportController.java), [InvoiceController.java](city-shop-load/src/main/java/com/cityshop/InvoiceController.java), [LoadTest.java](city-shop-load/src/main/java/com/cityshop/LoadTest.java) |
| 5. Caching | [CityShopApplication.java](city-shop-cache/src/main/java/com/cityshop/CityShopApplication.java), [ProductService.java](city-shop-cache/src/main/java/com/cityshop/ProductService.java), [application.properties](city-shop-cache/src/main/resources/application.properties), [pom.xml](city-shop-cache/pom.xml) |
| 6. Events Between Classes | [OrderService.java](city-shop-events/src/main/java/com/cityshop/OrderService.java), [MailService.java](city-shop-events/src/main/java/com/cityshop/MailService.java), [PointsService.java](city-shop-events/src/main/java/com/cityshop/PointsService.java), [StockService.java](city-shop-events/src/main/java/com/cityshop/StockService.java), [OrderPlaced.java](city-shop-events/src/main/java/com/cityshop/OrderPlaced.java), [GiftService.java](city-shop-events/src/main/java/com/cityshop/GiftService.java) |
| 7. Messages with Kafka | [application.properties](city-mail/src/main/resources/application.properties), [MailListener.java](city-mail/src/main/java/com/citymail/MailListener.java), [OrderPlaced.java](city-mail/src/main/java/com/citymail/OrderPlaced.java), [ErrorConfig.java](city-mail/src/main/java/com/citymail/ErrorConfig.java), [OrderController.java](city-shop-kafka/src/main/java/com/cityshop/OrderController.java), [application.properties](city-shop-kafka/src/main/resources/application.properties) |
| 8. Case Study: Order Emails | [MailStatus.java](city-shop-mails/src/main/java/com/cityshop/MailStatus.java), [OrderMail.java](city-shop-mails/src/main/java/com/cityshop/OrderMail.java), [OrderMailRepository.java](city-shop-mails/src/main/java/com/cityshop/OrderMailRepository.java), [OrderService.java](city-shop-mails/src/main/java/com/cityshop/OrderService.java), [MailSender.java](city-shop-mails/src/main/java/com/cityshop/MailSender.java), [MailJob.java](city-shop-mails/src/main/java/com/cityshop/MailJob.java), [PracticeMailServer.java](city-shop-mails/src/main/java/com/cityshop/PracticeMailServer.java) |

All prompts from the videos are in [prompts.md](prompts.md).

Eight small projects. Open each of them in IntelliJ as its own project.

| Project | Lectures | Port |
|---|---|---|
| `city-shop-async` | 1 and 2 | 8080 |
| `city-shop-jobs` | 3 | 8080 |
| `city-shop-load` | 4 | 8080 |
| `city-shop-cache` | 5 | 8080 |
| `city-shop-events` | 6 | 8080 |
| `city-shop-kafka` | 7, the shop | 8080 |
| `city-mail` | 7, the mail program | 8081 |
| `city-shop-mails` | 8 | 8080 |

Lecture 7 needs Kafka. With Docker, it is one line: `docker run -p 9092:9092 apache/kafka`. Start it first, then `city-shop-kafka`, then `city-mail`.

The folders `without-async`, `trap` and `with-error` hold the old or the wrong versions from the videos. Copy them over the class in the project, if you want to see the problem yourself.

In lecture 8, `PracticeMailServer` is a mail server with a switch: `PUT http://localhost:8080/mailserver/off` (or `on`). It does not send real mails. The query for Monday morning is in `city-shop-mails/monday.sql`.

Here you find the last version of every file.
