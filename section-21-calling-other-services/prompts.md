# Prompts of section 21: Calling Other Services

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
I need the other side for my exercises: a small parcel company, a separate program on port 9090, everything in the memory. GET /rates/{pin} gives pin, days and price, an unknown pin gives 404. POST /parcels books a parcel with a number (CP-1001). And two bad pins: 999999 answers after 30 seconds, 888888 gives 503 two times, and the third time a good answer. Print one line for every request.
```

## 2. Calling an API with RestClient

```text
A parcel company runs on http://localhost:9090. GET /rates/560001 gives {"pin":"560001","days":3,"price":90}, GET /rates gives a list of them. Write the record Rate, ParcelService with the RestClient (the address comes from application.properties: parcel.url) and DeliveryController with GET /delivery/{pin} and GET /delivery.
```

```text
With an unknown pin, my customer sees a 500 now. A 404 of the parcel company becomes a 404 with the text "We do not deliver to 123456" for my customer, with onStatus.
```

```text
Here is a real answer of GET /track/CP-1001: {"parcel_no":"CP-1001","status":"ON_THE_WAY","eta":"2027-01-08","weight_kg":2.4,"stops":[{"city":"Pune","at":"2027-01-06T09:30:00"}, ...]}. Make the records, with good Java types and names, and an enum for the status, that also survives a new status. Then track(number) and GET /delivery/track/{number}. Tell me what you had to guess.
```

## 3. HTTP Service Clients

```text
These are the curl lines from the page of a parcel company: curl http://localhost:9090/rates/560001 ; curl http://localhost:9090/rates ; curl -X POST http://localhost:9090/parcels -H "Content-Type: application/json" -d '{"pin":"560001","product":"Lamp"}'. Make one interface ParcelClient (HTTP service client), ParcelConfig with the group parcel, the lines for application.properties, and DeliveryController.
```

```text
The parcel company wants a header X-Shop-Key with a key in every call of this group. The key comes from the environment (PARCEL_KEY), without a change in ParcelClient.
```

## 4. Timeouts and Retries

```text
At most 1 second for the connection and 2 seconds for the answer, only for the group parcel. And ParcelErrors (@RestControllerAdvice): a timeout gives 504, a 5xx of the parcel company gives 502, both with a friendly text. A 404 of the parcel company stays a 404.
```

```text
DeliveryService with rate(pin) and @Retryable of Spring Framework 7: at most 3 retries, 500 ms pause, every pause twice as long, only for 5xx answers and for a ResourceAccessException, never for a 404. And the configuration class for it.
```

```text
Add up for me: how long does a customer wait at most, when the parcel company never answers? 1 second connection, 2 seconds answer, 3 retries, 500 ms pause, every pause twice as long. Only a table.
```

```text
The parcel company accepts a header Idempotency-Key for POST /parcels now: the same key again gives the same parcel, no second booking. Change book() in ParcelClient and DeliveryService, with the same @Retryable. DeliveryController makes one new key (UUID) for each order of a customer.
```

## 5. Circuit Breaker

```text
This is too difficult for a beginner. Write the class CircuitBreaker again, as simple as possible, at most 60 lines: the fields state, failures and openUntil. call() asks allowed(), then calls the other side without a lock, then success() or failure(). In HALF_OPEN only one try is allowed. DeliveryService uses it: 3 failures, 10 seconds, the fallback is new Rate(pin, 7, 100).
```

```text
Before I run it, play it through on paper. The parcel company is down. Requests come at second 0, 1, 2, 3, 6, 13 and 14; at second 20 the company is back, and requests come at second 24 and 25. Only a table: second, state before, do we call, customer gets, state after.
```

```text
A wrong pin gives a 404, and three wrong pins of one customer open the breaker for all customers. The smallest change in call(): a HttpClientErrorException is not a failure of the parcel company, it goes on to the caller, and it counts as a success.
```

## 6. Case Study: Currency Converter

```text
A small program ExchangeOffice, port 9091: GET /rates/EUR gives {"currency":"EUR","rupees":104.35,"day":"2027-01-08"}. PUT /mood/{mood}: GOOD, SLOW (10 seconds) or BROKEN (503). And the converter: GET /convert?rupees=2500&to=EUR. A rate younger than 10 minutes comes from the memory. If the office is slow or broken: the last known rate with fresh false. If there is none: 503 with a text. Unknown currency 404. BigDecimal, 2 digits, HALF_EVEN.
```

```text
RateServiceTest with JUnit and Mockito (RateClient is a mock) and a clock that I can move, 5 short tests: the office is asked only once in 10 minutes, after 11 minutes it is asked again, a timeout gives the last known rate with fresh false, a timeout without a known rate gives NoRate, an unknown currency gives 404.
```

```text
Now be honest: what is faked in these tests, and which mistakes in the real program would they never see? Only a table with 4 rows.
```

```text
The test RealCallTest without a mock for the client: @SpringBootTest, and the other side is a small HttpServer of the JDK on a free port. 3 tests: the JSON of the office is read correctly, an answer after 4 seconds gives NoRate and the test needs less than 3 seconds, a 503 gives NoRate.
```
