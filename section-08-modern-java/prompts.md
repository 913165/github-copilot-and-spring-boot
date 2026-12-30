# Prompts of section 8: Modern Java

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create ToyShopOld in the package modern with a main method in the old Java 7 style. A list of the prices 250, 90, 400, 60 and 150. Make a new list of all prices from 100 up, sort it with Collections.sort, and print each price with Rs. in front with a loop.
```

```text
Create ToyShop in the package modern. It does the same as ToyShopOld, but in the newest Java 25 style with a stream. No preview features.
```

## 2. Lambdas

```text
Create an interface Discount in the package lambdas with one method apply that takes an int price and returns an int, with @FunctionalInterface. Then create DiscountShop with a main method. First a Discount half as an anonymous class, then a Discount tenOff as a lambda that takes 10 away. A static method show takes a label, a price and a Discount, and prints label: result. Call it with both, and with a third lambda written directly in the call that gives 20 percent off. The price is 500.
```

```text
Create FourHelpers in the package lambdas with a main method. One Predicate that checks if a text is longer than 5 letters, one Function that gives the length of a text, one Consumer that prints Hello and the text, and one Supplier that gives the text Guest. Use each one one time with the name Shreya, and print the results.
```

```text
Create LambdaTrap in the package lambdas with a main method. A normal int counter = 0. A list of the names Dev and Lily. In names.forEach with a lambda, increase the counter. Print the counter. Do not repair it, I want to see the build error.
```

```text
Look at this lambda: player -> player.score() > 50 && !player.name().isBlank(). Say it as one normal English sentence.
```

## 3. Streams: filter and map

```text
Create a record Movie in the package streams with title, year and rating as double. Then create MovieNight with a main method. A list of 5 films with invented titles: Blue Moon 2021 8.1, Fast Train 2018 6.4, Old Clock 2023 7.9, Last Mango 2024 8.8, Paper Boat 2016 7.2. With a stream, take the films with a rating of 7.5 or more, sort them by rating with the best one first, take only the titles in capital letters, make a list and print it.
```

```text
Create StreamSteps in the package streams with a main method. A stream of the numbers 1, 2, 3, 4. Filter the even numbers and print Check and the number in the filter. Map them to number times 10 and print Change and the number in the map. Print the final list at the end.
```

```text
Create StreamTwice in the package streams with a main method. A stream of the names Ishaan and Molly in a variable. Print the count, and then try to print every name with the same variable. Do not repair it, I want to see the problem.
```

```text
Look at the stream in MovieNight. Make a table with two columns: the step, and what is in the stream after this step. Very short.
```

## 4. Streams: Totals and Groups

```text
Create a record Sale in the package totals with product, city and amount as int. Then create SalesNumbers with a main method. A list: Lamp Mumbai 1200, Chair Leeds 3400, Lamp Leeds 1500, Table Mumbai 8000, Chair Mumbai 2900. With streams, print the total, the average, and the product of the biggest sale, each with a short label.
```

```text
Create SalesGroups in the package totals with the same list of sales. With streams and Collectors, print the total amount for each city, the number of sales for each product, and all sales in two groups, from 3000 up and below, only with the product names. Use TreeMap for the first two.
```

```text
Create EmptySales in the package totals with a main method. An empty list of Integer amounts. Print the sum with a stream, then print the average with getAsDouble. Do not repair it, I want to see the problem.
```

```text
Create NameLine in the package totals with a main method. A list of the names Tara, Jacob and Nikhil. I want exactly this output, in one line: Team: Tara | Jacob | Nikhil (3 people). Use Collectors.joining.
```

## 5. Optional: No More Null Errors

```text
Create a record Guest in the package optionals with name and room as int. Then create HotelDesk with a method findGuest that takes a List of Guest and a name, and returns an Optional of Guest with a stream. In main, the guests are Aditya 12 and Sophie 27. Look for Sophie and for Martin. Print the room of Sophie with map and orElse, and for Martin print no room with the same way. At the end use ifPresentOrElse for Martin to print Not found.
```

```text
Create OptionalTrap in the package optionals with a main method. An empty Optional of String called nickname. Print nickname.get(). Do not repair it, I want to see the problem.
```

```text
Create OptionalChain in the package optionals with a main method. A static method show takes an Optional of String and returns: the text without spaces at the ends, only if it is not empty after that, in capital letters, or the word NOBODY. Call it with Optional.of(" riya "), with Optional.of(" ") and with Optional.ofNullable(null), and print the three results.
```

```text
Look at this method: String city(User user) { return user.getAddress().getCity(); }. List the places that can be null. One very short line for each place. No code.
```

## 6. Dates and Times

```text
Create TripPlan in the package dates with a main method. The start is LocalDate 28 December 2026, the trip takes 6 days. Print the start, the last day of the trip, the day of the week of the start, and how many days are between 1 December 2026 and the start, each with a short label.
```

```text
Create DateTrap in the package dates with a main method. A LocalDate invoice of 31 January 2027. Call invoice.plusDays(30) without saving the result, and print invoice. Then print invoice.plusMonths(1). I want to show the typical mistake.
```

```text
Create DateText in the package dates with a main method. Read the text 05/03/2027 with a DateTimeFormatter dd/MM/yyyy into a LocalDate and print it. Then print the same date in the form 5 March 2027 with Locale.ENGLISH.
```

```text
Create OnlineMeeting in the package dates with a main method. A meeting is on 10 March 2027 at 15:30 in Asia/Kolkata. Print the time in Europe/London and in America/New_York, only day and time in the form Wed 10:00.
```

## 7. Pattern Matching

```text
Create OldCheck in the package patterns with a method info that takes an Object, with if, instanceof and casts in the old style: for a String its length, for an Integer the double value, and for everything else unknown. In main, call it with hello, 21 and 3.5. Then create NewCheck that does the same with a modern switch.
```

```text
Create in the package patterns: a sealed interface Payment that permits three records: Card with the last four digits as String, Cash with an amount given as int, and Upi with an id as String. Then create PaymentDesk with a method describe that takes a Payment and uses a switch with record patterns to return a text. For Cash, use when for an amount given above 2000 with the text Please check the note. In main, print describe for Card 4417, Cash 500, Cash 5000 and Upi neha@bank.
```

```text
Now add a fourth payment type Voucher with a code as String to the sealed interface Payment. Change only Payment and add the record. Do not change PaymentDesk, I want to see what the compiler says.
```

## 8. var, Text Blocks and Other Updates

```text
Create VarDemo in the package updates with a main method. Use var for a map from a city to a list of names with one entry, for a loop over its entries, and for a normal text. Print the entries.
```

```text
Create EmailText in the package updates with a main method. A text block with a short email to a customer: Dear %s, your order %d is ready. You can collect it until %s. Best regards, City Shop. Use formatted with the name Jennifer, the order 1204 and Friday, and print it.
```

```text
Create a small Java 25 file Hello.java with an instance main method, without a class and without public static, that asks for a name with IO.readln and prints Hello and the name with IO.println.
```

```text
Look at this old line: String s = null; if (list != null && !list.isEmpty()) { s = list.get(list.size() - 1); } Tell me 3 features of modern Java that could make old code like this better. A list with the best one first, one short line each.
```

## 9. Case Study: Sales Report

```text
Here are some real lines from our shop file:
2027-01-05;Mumbai;Lamp;1200
2027-01-09;Leeds;Chair;3400
2027-01-17;Mumbai;Table;8000
...
Look at the lines and create the right record Order in the package report, with good types. Then create OrderFile in the same package with a static method load that has these lines in a text block and returns a List of Order with a stream.
```

```text
Create MonthReport in the package report with a static method create that takes a List of Order and a YearMonth and returns the report as a String. If there are no orders in this month, return No orders in and the month. If not, use a text block with formatted: the month, the number of orders, the total in rupees, the best city, and the products with their totals, sorted by the biggest total first, one in each line with a dash in front. Use small private methods for the best city and the products.
```

```text
Create ReportApp in the package report with a main method that loads the orders and prints the report for January 2027, for February 2027 and for March 2027.
```
