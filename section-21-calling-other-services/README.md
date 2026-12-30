# Section 21: Calling Other Services

| Lecture | Code |
|---|---|
| 1. Introduction | [application.properties](city-parcel/src/main/resources/application.properties), [ParcelController.java](city-parcel/src/main/java/com/cityparcel/ParcelController.java) |
| 2. Calling an API with RestClient | [application.properties](city-shop-restclient/src/main/resources/application.properties), [ParcelService.java](city-shop-restclient/src/main/java/com/cityshop/ParcelService.java), [DeliveryController.java](city-shop-restclient/src/main/java/com/cityshop/DeliveryController.java), [pom.xml](city-shop-restclient/pom.xml), [Rate.java](city-shop-restclient/src/main/java/com/cityshop/Rate.java), [Tracking.java](city-shop-restclient/src/main/java/com/cityshop/Tracking.java) |
| 3. HTTP Service Clients | [NewParcel.java](city-shop-delivery/src/main/java/com/cityshop/NewParcel.java), [Parcel.java](city-shop-delivery/src/main/java/com/cityshop/Parcel.java), [ParcelClient.java](city-shop-delivery/src/main/java/com/cityshop/ParcelClient.java), [ParcelConfig.java](city-shop-delivery/src/main/java/com/cityshop/ParcelConfig.java), [DeliveryController.java](city-shop-delivery/src/main/java/com/cityshop/DeliveryController.java), [application.properties](city-shop-delivery/src/main/resources/application.properties) |
| 4. Timeouts and Retries | [application.properties](city-shop-delivery/src/main/resources/application.properties), [ParcelErrors.java](city-shop-delivery/src/main/java/com/cityshop/ParcelErrors.java), [DeliveryService.java](city-shop-delivery/src/main/java/com/cityshop/DeliveryService.java), [DeliveryConfiguration.java](city-shop-delivery/src/main/java/com/cityshop/DeliveryConfiguration.java), [DeliveryController.java](city-shop-delivery/src/main/java/com/cityshop/DeliveryController.java), [ParcelClient.java](city-shop-delivery/src/main/java/com/cityshop/ParcelClient.java) |
| 5. Circuit Breaker | [State.java](city-shop-breaker/src/main/java/com/cityshop/State.java), [CircuitBreaker.java](city-shop-breaker/src/main/java/com/cityshop/CircuitBreaker.java), [DeliveryService.java](city-shop-breaker/src/main/java/com/cityshop/DeliveryService.java) |
| 6. Case Study: Currency Converter | [RateController.java](exchange-office/src/main/java/com/exchangeoffice/RateController.java), [RateClient.java](converter/src/main/java/com/converter/RateClient.java), [OfficeRate.java](converter/src/main/java/com/converter/OfficeRate.java), [RateService.java](converter/src/main/java/com/converter/RateService.java), [ConverterController.java](converter/src/main/java/com/converter/ConverterController.java), [application.properties](exchange-office/src/main/resources/application.properties), [application.properties](converter/src/main/resources/application.properties), [RateServiceTest.java](converter/src/test/java/com/converter/RateServiceTest.java), [RealCallTest.java](converter/src/test/java/com/converter/RealCallTest.java) |

All prompts from the videos are in [prompts.md](prompts.md).

Six small projects. Open each of them in IntelliJ as its own project. Always start two of them: the other side first.

| Project | Lectures | Port | Environment variable |
|---|---|---|---|
| `city-parcel` | 1 to 5, the parcel company | 9090 | `PARCEL_KEY` |
| `city-shop-restclient` | 2 | 8080 | - |
| `city-shop-delivery` | 3 and 4 | 8080 | `PARCEL_KEY` |
| `city-shop-breaker` | 5 | 8080 | `PARCEL_KEY` |
| `exchange-office` | 6, the other side | 9091 | - |
| `converter` | 6 | 8080 | - |

Choose your own value for `PARCEL_KEY`, and use the same one in both programs. In IntelliJ: Run, Edit Configurations, Environment variables.

In the lectures 1 and 2, the parcel company does not ask for a key yet. This version is in `city-parcel/without-key`. Copy it over `ParcelController.java`, if you want to try `city-shop-restclient`.

The bad days: the pin `999999` answers after 30 seconds, `888888` is broken two times, and `777777` books a parcel at once, but answers too late. The exchange office changes its mood with `PUT http://localhost:9091/mood/SLOW` (or `BROKEN`, or `GOOD`).

The rates are invented. `CircuitBreaker` is only for learning. In a real project, take a library.

Here you find the last version of every file.
