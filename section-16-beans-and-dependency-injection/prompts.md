# Prompts of section 16: Beans and Dependency Injection

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Without Spring: create OldShop, one file with nested static classes. PriceList has a map with Lamp 1200 and Chair 3400. CartService gets the PriceList in the constructor and has total(List<String> names). CartPrinter gets the CartService and prints the total. The main method creates all objects by hand with new, and prints the total of Lamp and Chair.
```

```text
Explain dependency injection with a picture from daily life. Give me 3 pictures, one short sentence for each, no technical words.
```

## 2. Your First Bean

```text
Create VisitCounter, a Spring component that counts with an AtomicInteger and has the method next(). Create VisitController: the address /visits returns the text You are visitor number 1, and so on. Use constructor injection.
```

```text
Which of these should be Spring beans, and why? Product (a record with name and price), VisitCounter, ProductController, LocalTime. A table with 4 rows: class, bean yes or no, why in maximum 5 words.
```

## 3. Constructor Injection

```text
Create DeliveryFee, a component with the method fee(int total): 0 from 2000, else 80. Create CartService, a service with the method pay(int total) that adds the fee. Create CartController: the address /cart returns the text You pay 1280 rupees for a total of 1200. Use the old style on purpose: field injection with @Autowired.
```

```text
Change CartService and CartController to constructor injection with final fields.
```

```text
Create CartServiceTest with JUnit and without Spring: 1200 costs 1280, and 2000 costs 2000. Create the objects with new. Two test methods.
```

```text
Why is constructor injection better than field injection? 3 reasons, maximum 7 words each.
```

## 4. Configuration Classes

```text
Create ClockConfig, a configuration class with a bean of java.time.Clock for the time zone Asia/Kolkata. Create HoursController: the address /status uses LocalTime.now(clock), ShopHours, and the settings shop.opens and shop.closes with @Value. The Clock comes with the constructor.
```

```text
Create HoursControllerTest with JUnit and without Spring: with Clock.fixed it is 17:59 in Asia/Kolkata and the shop is open, and 18:00 and the shop is closed. The shop opens at 09:00 and closes at 18:00.
```

```text
When do I use @Component, and when @Bean? A table with 4 rows: my class, use, why in maximum 5 words. The rows: my own CartService, Clock from Java, a class from a library, my own controller.
```

## 5. Choosing Between Two Beans

```text
Create the interface Wrapping with the method String wrap(String gift). Create two components, PaperWrap (Lamp in blue paper) and BoxWrap (Lamp in a wooden box). Create WrapController: the address /wrap wraps a Lamp. It gets one Wrapping in the constructor.
```

```text
Make PaperWrap the standard with @Primary. Change WrapController: it gets the standard Wrapping, and also the box with @Qualifier. /wrap uses the standard, /wrap/box uses the box.
```

```text
Create WrapListController: the address /wraps gets a List<Wrapping> in the constructor, wraps a Chair with each of them, and returns a List<String>.
```

```text
My log says: Parameter 0 of constructor in com.cityshop.WrapController required a single bean, but 2 were found: boxWrap, paperWrap. Tell me in three short lines: what happened, the first way to fix it, the second way to fix it.
```

## 6. Your Own Settings Class

```text
Create the record ShopSettings with @ConfigurationProperties for the prefix shop: String name, String city, int maxItems with the default 10, List<String> holidays, Duration pickupTime. Create SettingsController: the address /settings returns the ShopSettings. Show me CityShopApplication with @ConfigurationPropertiesScan too, and the lines for application.properties: City Shop, Pune, the holidays Diwali and Christmas, the pickup time 30m.
```

```text
My project uses these names with @Value: shop.name, shop.city, mail.from, mail.host, mail.port, delivery.fee, delivery.free-from. Which settings records should I create? A table: record, fields.
```

## 7. Profiles: Test and Live

```text
Create application-test.properties and application-live.properties for City Shop. Test: port 8081, shop.name City Shop TEST, shop.max-items 3. Live: port 8080, shop.name City Shop, shop.max-items 25.
```

```text
Compare my two files. Test has: server.port, shop.name, shop.max-items, shop.opens, shop.closes. Live has: server.port, shop.name, shop.max-items, shop.opens. What is missing in live, and what will happen at the start? Two short lines.
```

## 8. Case Study: Message Sender

```text
Create the record Customer with name and phone. Create the interface MessageSender with void send(String phone, String text). Create ScreenSender, a component for every profile except live: it prints SCREEN, the phone and the text. Create SmsSender, a component only for the profile live: it prints SMS, the phone and the text. Create ReminderService: remind(List<Customer> customers) sends Hello Anita, your order is ready. to every customer and returns how many. Create ReminderController: the address /remind reminds Anita (00000 11111) and Thomas (00000 22222), and returns the text 2 messages sent.
```

```text
Create ReminderServiceTest with JUnit and without Spring and without Mockito: a lambda as MessageSender collects the texts in a list. Check the number and the first text.
```

```text
My program will send real text messages to customers soon. Which 4 questions must I answer before that? One very short line for each.
```
