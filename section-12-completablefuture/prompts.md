# Prompts of section 12: CompletableFuture

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create PizzaOrder in the package futures: supplyAsync bakes a pizza in 2 seconds and returns Margherita, thenAccept prints Ding! Your Margherita is ready. Main prints Reading a book, three times with a break of 500 milliseconds, then join.
```

```text
Explain CompletableFuture in one sentence for each of these three people: my boss, a new colleague, a senior developer.
```

## 2. Your First CompletableFuture

```text
Create LostPizza in the package futures: the same supplyAsync and thenAccept, but main only prints I am leaving and ends without join. Do not repair it, I want to see that nothing comes.
```

```text
Create NewsLetter in the package futures: runAsync with an own fixed thread pool with 2 threads (try with resources) for 3 emails to Vikram, Hannah and Leo, 500 milliseconds each, printing Sent to, the name and by and the thread name. Wait for all with allOf.
```

```text
In this code: CompletableFuture.runAsync(() -> send(name), pool); CompletableFuture.supplyAsync(() -> bake()); System.out.println("I am leaving"); which thread runs which line? Three short lines.
```

## 3. Chaining Steps

```text
Create CoffeeChain in the package futures: supplyAsync gives the text beans, thenApply makes it ground beans, thenApply makes it coffee from ground beans, thenAccept prints it, thenRun prints Clean the kitchen. Then join.
```

```text
Create LoyaltyPoints in the package futures: two static methods: findCustomer(String email) returns a CompletableFuture of a customer number (int) after 500 milliseconds, loadPoints(int number) returns a CompletableFuture of points after 500 milliseconds. Main uses thenCompose and prints Points: 340.
```

```text
Draw this chain in one line with arrows, with the value after each step: supplyAsync gives beans, thenApply ground beans, thenApply coffee, thenAccept prints it, thenRun prints Clean the kitchen.
```

## 4. Combining Results

```text
Create TripPrice in the package futures: a flight price 21000 after 2 seconds and a hotel price 9000 after 1 second, both with supplyAsync, thenCombine adds them. Print the total and how many seconds it took.
```

```text
Create FastestTaxi in the package futures: 3 taxis answer after 900, 400 and 700 milliseconds with their name City Cab, Blue Taxi, Quick Ride. anyOf, print First: and the name.
```

```text
Create PhotoUpload in the package futures: a List of 4 file names, one CompletableFuture for each that returns the size after 500 milliseconds, then allOf, then the sum of all sizes with a stream and join.
```

```text
Two results into one, wait for ten uploads, take the fastest of three taxis. Which CompletableFuture method for each? A table: I want, method.
```

## 5. Handling Errors

```text
Create WeatherError in the package futures: supplyAsync throws an IllegalStateException with the text Weather service is down. Main calls join without a catch. Do not repair it, I want to see the exception.
```

```text
Now change WeatherError: use exceptionally and give back No weather today, and print the message of the error too.
```

```text
Create ParcelStatus in the package futures: a method check(int number) with supplyAsync that throws an IllegalArgumentException for a number below 1, or else returns On the way. Use handle to make one text for both cases. Call it for 7 and for 0 and print both.
```

```text
A chain has three steps: load the customer, load the points, print them. What happens when step 1 fails, when step 2 fails, and when step 3 fails, if exceptionally stands at the end? A table with 3 rows: the error is in, what still runs, what I see.
```

## 6. Timeouts

```text
Create SlowBank in the package futures: a balance that comes after 5 seconds. First orTimeout after 1 second with exceptionally that prints the class name of the error and returns -1. Print the result and the seconds.
```

```text
Create OldPrice in the package futures: a live price 520 that comes after 3 seconds, completeOnTimeout with the last known price 500 after 1 second. Print the price.
```

```text
I need a timeout for a login, for a search, and for a big yearly report. Give me a good number for each and the reason. A table.
```

## 7. Case Study: Price Comparison

```text
Create a record Offer with shop and price as int in the package futures, no main. Create Shops, no main, with a static method ask(String shop, int millis, int price) that returns a CompletableFuture of Offer after this time, and throws an IllegalStateException with the shop name and is offline when the price is 0. And PriceApp with main: Toy World 400 ms 899, Kids Corner 900 ms 749, Play House 200 ms 0, Fun Store 6000 ms 699. For each shop a timeout of 2 seconds, and errors become an empty Optional with a printed line. Wait for all, print the offers sorted by price, the best one, and the seconds.
```

```text
loadPoints(int number) returns a CompletableFuture. After findCustomer, do I need thenApply or thenCompose? One word, and one short reason.
```
