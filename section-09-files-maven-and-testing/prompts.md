# Prompts of section 9: Files, Maven and Testing

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create FirstNote in the package files with a main method. Write the text Buy milk into the file note.txt with Files.writeString, read it again with Files.readString, and print it with the label From the file.
```

```text
Look at this program: Files.writeString(Path.of("note.txt"), "Buy milk"); String text = Files.readString(Path.of("note.txt")); What does this program leave on my computer after it is finished? And what happens to an old note.txt? Two very short lines.
```

## 2. Reading and Writing Files

```text
Create VisitorBook in the package files. A static method add takes a name and adds it as a new line at the end of the file visitors.txt, the file is created if it is not there. A static method show reads all lines and prints them with numbers. In main add Rohan and Emily, then show.
```

```text
Create MenuFile in the package files with a main method that reads all lines of menu.txt with Files.readAllLines and prints them. The file does not exist. Let main have throws IOException. Do not repair it, I want to see the problem.
```

```text
Now change MenuFile: check with Files.notExists and print the full path where the program looks for the file, with toAbsolutePath, and stop. No try catch.
```

```text
Create SalesMaker in the package files: it writes the file sales.csv with 100000 lines like 2027-01-05;Mumbai;Lamp;1200. The day in January, the city (Mumbai, Leeds, Pune, London), the product and the price are random, with new Random(7).
```

```text
Create BigFile in the package files with a main method that opens the file sales.csv with Files.lines in a try with resources and prints how many lines contain the word Mumbai.
```

## 3. Maven Projects

```text
Create a pom.xml for a small Maven project: groupId com.cityshop, artifactId shop-app, version 1.0, Java 25 with maven.compiler.release, UTF-8, no dependencies, no plugins.
```

```text
Create Welcome in the package shop with a main method that prints Welcome to City Shop.
```

```text
Here is a pom.xml with modelVersion, groupId, artifactId, version, name, description, url, properties with maven.compiler.release and project.build.sourceEncoding. Which lines can I delete, and the project still works in the same way? One very short line.
```

## 4. Adding a Library

```text
Create Product in the package shop as a record with name and price as int, and ProductJson in the package shop with a main method that uses Gson: turn new Product("Lamp", 1200) into json with pretty printing and print it, then read the text {"name":"Chair","price":3400} into a Product and print its name.
```

```text
Give me only the dependency block for Gson 2.14.0 for my pom.xml.
```

```text
Is com.google.code.gson:gson the right name for Gson in Maven? And why should I check a library name from an AI before I use it? Two short sentences.
```

## 5. Your First Test with JUnit

```text
Give me only the dependency block for JUnit Jupiter 6.1.3 with the scope test.
```

```text
Create PriceCalculator in the package shop with a static method total(int price, int quantity). From 10 pieces on there is a discount of 10 percent. A quantity below 1 throws an IllegalArgumentException with the text Quantity must be at least 1.
```

```text
Create PriceCalculatorTest with JUnit 6 in the package shop with only one test noDiscountForTwoPieces that checks that total(100, 2) is 200.
```

```text
These are my tests, now write only the method for them: assertEquals(0, Delivery.fee(500)); assertEquals(40, Delivery.fee(499)); assertEquals(40, Delivery.fee(1)). Class Delivery in the package shop with a static method fee.
```

## 6. Writing Tests with Copilot

```text
Now write the full PriceCalculatorTest for PriceCalculator with JUnit 6. One parameterized test with CsvSource for the quantities 1, 9, 10 and 11 at the price 100 with the right totals, and one test for the exception with quantity 0 that also checks the message. Short, clear names.
```

```text
Look at PriceCalculator and at your tests. Give me 3 small changes in PriceCalculator that a good test must notice, for example another sign. One short line each. No code.
```

## 7. Saving Your Code with Git

```text
Create a .gitignore for a Java Maven project in IntelliJ IDEA. Maximum 6 lines, no comments.
```
