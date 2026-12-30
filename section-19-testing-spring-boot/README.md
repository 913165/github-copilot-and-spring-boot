# Section 19: Testing Spring Boot

| Lecture | Code |
|---|---|
| 1. Introduction | [DeliveryFee.java](city-shop/src/main/java/com/cityshop/DeliveryFee.java), [DeliveryFeeTest.java](city-shop/src/test/java/com/cityshop/DeliveryFeeTest.java) |
| 2. Testing with Mockito | [OrderMail.java](city-shop/src/main/java/com/cityshop/OrderMail.java), [OrderService.java](city-shop/src/main/java/com/cityshop/OrderService.java), [OrderServiceTest.java](city-shop/src/test/java/com/cityshop/OrderServiceTest.java) |
| 3. Testing an API | [ProductController.java](city-shop/src/main/java/com/cityshop/ProductController.java), [NewProduct.java](city-shop/src/main/java/com/cityshop/NewProduct.java), [ProductControllerTest.java](city-shop/src/test/java/com/cityshop/ProductControllerTest.java), [NewProductTest.java](city-shop/src/test/java/com/cityshop/NewProductTest.java), [ShopTest.java](city-shop/src/test/java/com/cityshop/ShopTest.java) |
| 4. Testing the Database Layer | [ProductRepository.java](city-shop/src/main/java/com/cityshop/ProductRepository.java), [pom.xml](city-shop/pom.xml), [ProductRepositoryTest.java](city-shop/src/test/java/com/cityshop/ProductRepositoryTest.java), [ProductListTest.java](city-shop/src/test/java/com/cityshop/ProductListTest.java) |
| 5. Tests on a Real Database | [MonthCount.java](clinic/src/main/java/com/cityclinic/MonthCount.java), [VisitRepository.java](clinic/src/main/java/com/cityclinic/VisitRepository.java), [MonthCountTest.java](clinic/src/test/java/com/cityclinic/MonthCountTest.java), [pom.xml](clinic/pom.xml) |
| 6. Finding Missing Tests | [Discount.java](city-shop/src/main/java/com/cityshop/Discount.java), [DiscountTest.java](city-shop/src/test/java/com/cityshop/DiscountTest.java) |
| 7. Case Study: Testing the Clinic | [VisitService.java](clinic/src/main/java/com/cityclinic/VisitService.java), [V1__create_visit.sql](clinic/src/main/resources/db/migration/V1__create_visit.sql), [VisitServiceTest.java](clinic/src/test/java/com/cityclinic/VisitServiceTest.java), [VisitControllerTest.java](clinic/src/test/java/com/cityclinic/VisitControllerTest.java), [VisitRepositoryTest.java](clinic/src/test/java/com/cityclinic/VisitRepositoryTest.java), [ClinicRushTest.java](clinic/src/test/java/com/cityclinic/ClinicRushTest.java), [MissingRulesTest.java](clinic/src/test/java/com/cityclinic/MissingRulesTest.java) |

All prompts from the videos are in [prompts.md](prompts.md).

`city-shop/` holds the tests of the lectures 1, 2, 3, 4 and 6. `clinic/` holds the tests of the lectures 5 and 7. Open each of them in IntelliJ as its own project. Right-click on `src/test/java`, and choose Run.

Here you find the last version of every file: the bugs from the videos are repaired. `src/test/resources/application.properties` gives the tests their own database in the memory. `ConsoleOrderMail` is a small mail for the running program, it only prints the text.

`MonthCountTest` in the clinic needs Docker Desktop. It must be running. Without Docker, only this test is red.
