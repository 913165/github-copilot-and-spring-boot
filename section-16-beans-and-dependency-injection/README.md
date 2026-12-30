# Section 16: Beans and Dependency Injection

| Lecture | Code |
|---|---|
| 1. Introduction | [OldShop.java](city-shop/src/main/java/com/cityshop/OldShop.java) |
| 2. Your First Bean | [VisitCounter.java](city-shop/src/main/java/com/cityshop/VisitCounter.java), [VisitController.java](city-shop/src/main/java/com/cityshop/VisitController.java) |
| 3. Constructor Injection | [DeliveryFee.java](city-shop/src/main/java/com/cityshop/DeliveryFee.java), [CartService.java](city-shop/src/main/java/com/cityshop/CartService.java), [CartController.java](city-shop/src/main/java/com/cityshop/CartController.java), [CartServiceTest.java](city-shop/src/test/java/com/cityshop/CartServiceTest.java) |
| 4. Configuration Classes | [HoursController.java](city-shop/src/main/java/com/cityshop/HoursController.java), [ClockConfig.java](city-shop/src/main/java/com/cityshop/ClockConfig.java), [HoursControllerTest.java](city-shop/src/test/java/com/cityshop/HoursControllerTest.java) |
| 5. Choosing Between Two Beans | [Wrapping.java](city-shop/src/main/java/com/cityshop/Wrapping.java), [PaperWrap.java](city-shop/src/main/java/com/cityshop/PaperWrap.java), [BoxWrap.java](city-shop/src/main/java/com/cityshop/BoxWrap.java), [WrapController.java](city-shop/src/main/java/com/cityshop/WrapController.java), [WrapListController.java](city-shop/src/main/java/com/cityshop/WrapListController.java) |
| 6. Your Own Settings Class | [InfoController.java](city-shop/src/main/java/com/cityshop/InfoController.java), [ShopSettings.java](city-shop/src/main/java/com/cityshop/ShopSettings.java), [SettingsController.java](city-shop/src/main/java/com/cityshop/SettingsController.java), [CityShopApplication.java](city-shop/src/main/java/com/cityshop/CityShopApplication.java), [application.properties](city-shop/src/main/resources/application.properties) |
| 7. Profiles: Test and Live | [application-test.properties](city-shop/src/main/resources/application-test.properties), [application-live.properties](city-shop/src/main/resources/application-live.properties), [application.properties](city-shop/src/main/resources/application.properties) |
| 8. Case Study: Message Sender | [Customer.java](city-shop/src/main/java/com/cityshop/Customer.java), [MessageSender.java](city-shop/src/main/java/com/cityshop/MessageSender.java), [ScreenSender.java](city-shop/src/main/java/com/cityshop/ScreenSender.java), [SmsSender.java](city-shop/src/main/java/com/cityshop/SmsSender.java), [ReminderService.java](city-shop/src/main/java/com/cityshop/ReminderService.java), [ReminderController.java](city-shop/src/main/java/com/cityshop/ReminderController.java), [ReminderServiceTest.java](city-shop/src/test/java/com/cityshop/ReminderServiceTest.java) |

All prompts from the videos are in [prompts.md](prompts.md).

`city-shop/` is the Spring Boot project after the last lecture of this section. Open this folder in IntelliJ as its own project, and run `CityShopApplication`. Then try /visits, /cart, /status, /wraps, /settings and /remind behind http://localhost:8080.

To start it with the test settings, add `--spring.profiles.active=test`. Then it answers on port 8081.

More than one lecture can work on the same file. Here you find its last version.
