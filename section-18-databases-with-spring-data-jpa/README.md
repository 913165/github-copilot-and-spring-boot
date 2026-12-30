# Section 18: Databases with Spring Data JPA

| Lecture | Code |
|---|---|
| 1. Introduction | [PlainDatabase.java](lecture-01/PlainDatabase.java) |
| 2. Connecting a Database | [DatabaseController.java](lecture-02/DatabaseController.java), [application.properties](lecture-02/application.properties), [pom.xml](lecture-02/pom.xml) |
| 3. Your First Entity | [Product.java](lecture-03/Product.java), [application.properties](lecture-03/application.properties) |
| 4. Repositories | [ProductController.java](lecture-04/ProductController.java), [ProductRepository.java](lecture-04/ProductRepository.java), [StartData.java](lecture-04/StartData.java), [kettle.json](lecture-04/kettle.json) |
| 5. Writing Your Own Queries | [PriceTag.java](lecture-05/PriceTag.java), [ProductRepository.java](lecture-05/ProductRepository.java), [QueryController.java](lecture-05/QueryController.java) |
| 6. Relationships | [Customer.java](lecture-06/Customer.java), [CustomerController.java](lecture-06/CustomerController.java), [CustomerRepository.java](lecture-06/CustomerRepository.java), [CustomerResponse.java](lecture-06/CustomerResponse.java), [OrderLine.java](lecture-06/OrderLine.java), [ShopOrder.java](lecture-06/ShopOrder.java), [StartData.java](lecture-06/StartData.java) |
| 7. The Slow Query Problem | [CustomerController.java](lecture-07/CustomerController.java), [CustomerRepository.java](lecture-07/CustomerRepository.java) |
| 8. Transactions | [GiftCard.java](lecture-08/GiftCard.java), [GiftCardController.java](lecture-08/GiftCardController.java), [GiftCardRepository.java](lecture-08/GiftCardRepository.java), [GiftCardService.java](lecture-08/GiftCardService.java), [StartData.java](lecture-08/StartData.java) |
| 9. Pages and Sorting | [PageResponse.java](lecture-09/PageResponse.java), [ProductController.java](lecture-09/ProductController.java), [SampleData.java](lecture-09/SampleData.java) |
| 10. Changing Tables with Flyway | [pom.xml](city-shop/pom.xml), [application.properties](city-shop/src/main/resources/application.properties), [V1__create_product.sql](city-shop/src/main/resources/db/migration/V1__create_product.sql), [Product.java](city-shop/src/main/java/com/cityshop/Product.java), [V2__add_stock.sql](city-shop/src/main/resources/db/migration/V2__add_stock.sql) |
| 11. Case Study: Clinic Visits | [V1__create_visit.sql](clinic/src/main/resources/db/migration/V1__create_visit.sql), [Visit.java](clinic/src/main/java/com/cityclinic/Visit.java), [VisitRepository.java](clinic/src/main/java/com/cityclinic/VisitRepository.java), [VisitRequest.java](clinic/src/main/java/com/cityclinic/VisitRequest.java), [VisitTakenException.java](clinic/src/main/java/com/cityclinic/VisitTakenException.java), [VisitService.java](clinic/src/main/java/com/cityclinic/VisitService.java), [VisitController.java](clinic/src/main/java/com/cityclinic/VisitController.java), [ClinicErrors.java](clinic/src/main/java/com/cityclinic/ClinicErrors.java), [Rush.java](clinic/src/main/java/com/cityclinic/Rush.java), [manju.json](clinic/requests/manju.json) |

All prompts from the videos are in [prompts.md](prompts.md).

`city-shop/` is the project after the lecture about Flyway. `clinic/` is the case study. Open each of them in IntelliJ as its own project. The folders `lecture-NN` hold the classes of the single lectures: copy them into your own project, step by step.

The database is the file `data/shop.mv.db` (or `data/clinic.mv.db`). Stop the program and delete the folder `data`, and you start with an empty database.

Start `ClinicApplication` first, and then `Rush`, to send 50 patients at the same moment.
