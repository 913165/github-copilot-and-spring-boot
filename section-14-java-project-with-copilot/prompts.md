# Prompts of section 14: Java Project with Copilot

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction and Plan

```text
Now a small project: a Maven project expense-book, package expenses. A family writes down what it spends. In the console you can add an expense, see all, delete one, and see a report. The data is saved in a file. Make a list of the classes that we need, one very short line for each. No code. Maximum 6 classes, no database, no frameworks.
```

```text
What did I forget to decide? Ask me the 3 most important questions, one short line each.
```

## 2. The Data Classes

```text
Create the enum Category with FOOD, TRAVEL, HOME, FUN. And the record Expense with LocalDate date, Category category, String text, int amount. The text must not be blank and the amount must be at least 1, or else an IllegalArgumentException with a clear message.
```

```text
Create ExpenseBook with a private list: add(Expense), all() returns a copy of the list sorted by date, remove(int number) removes the expense with this number in the sorted list, the first number is 1, and returns true, or false if the number does not exist.
```

```text
Create ExpenseBookTest with JUnit 6: a new expense is in the list, remove returns false for the numbers 0 and 5, and the list is sorted by date.
```

```text
What should be impossible in my Expense? Give me 5 wrong expenses that the record should not accept, one very short line for each. No code.
```

## 3. The Menu

```text
Create Menu with a constructor that takes an ExpenseBook and a Scanner, and a method run() that shows 1 Add 2 List 3 Delete 0 Exit in one line, reads the choice as text, and uses a switch with arrows. Private methods add, list and delete. In add, ask for category, text and amount in this order, the date is today. If something is wrong, print Please try again: and the message, and do not stop the program.
```

```text
Create ExpenseApp with a main method that creates the book and the scanner and starts the menu.
```

```text
When I start the program, the menu is not shown before I press Enter for the first time. Repair only the method run.
```

```text
You are a clumsy user of my console program for expenses. The program asks for a category, a text and an amount. Give me 5 inputs that you would type wrong. A table: field, input.
```

## 4. Saving to a File

```text
Create ExpenseFile with a Path in the constructor: save(List<Expense>) writes one line for each expense like 2027-01-05;FOOD;Bread;60, and load() reads them, and returns an empty list if the file is not there. Both throw IOException. Replace every semicolon in the text by a comma when you save, and use split when you load.
```

```text
Now change ExpenseApp: load the file expenses.txt at the start into the book, and save after the menu is finished.
```

```text
My expenses are saved in lines like 2027-01-05;FOOD;Bread;60. Give me 3 texts that could break this file.
```

## 5. Reports with Streams

```text
For my monthly report: give me a small list of 4 expenses in January 2027 and the right results that I can check by hand: the total, each category, the biggest one.
```

```text
Create Report with a static method create(List<Expense> expenses, YearMonth month) that returns a String: the month, the total, one line for each category with its total, the biggest first, and the biggest expense with its text. If there is nothing in this month, No expenses in and the month. Use streams and a text block.
```

```text
Now Menu needs a new point 4 Report: ask for the month like 2027-01, and print Report.create. Show the whole Menu with the repaired method run.
```

## 6. Tests and Bug Fixes

```text
Create ReportTest with JUnit 6 for Report: one test for an empty month, one test that checks that only the right month counts (use January 2027 and January 2026), and one test for the total. Use contains to check the text.
```

```text
Here is a version with a mistake: expenses.stream().filter(e -> e.date().getMonth() == month.getMonth()). What is wrong? One short line. Then the correct line.
```

```text
Create ExpenseFileTest with JUnit 6 and @TempDir: one test that saves two expenses, one of them with the text Bread; milk, loads them again and checks the list, and one test for a file that does not exist.
```

## 7. Review and Next Steps

```text
Review the whole project like a senior developer. Only 3 points, the most important first: what is the problem, and what do you suggest. One short line each.
```

```text
Now the program saves only at the end. I want that it saves after every add and every successful delete. Make the smallest change: Menu gets the ExpenseFile as a third parameter in the constructor, and a private method save that is called there. If saving fails, print Could not save: and the message. Show the whole Menu, and the changed ExpenseApp.
```

```text
Write a README.md for the project with maximum 12 lines: what it does, how to start it, how to run the tests.
```

```text
I have finished a Java course: collections, streams, tests, threads. Ask me 5 questions, from easy to hard, to find out what I did not really understand.
```
