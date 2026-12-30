# Prompts of section 7: Errors and Debugging

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create DinnerBill in the package mistakes with a main method. A bill of 1250 rupees and 4 friends, both int. Calculate the share of each friend as a double and print it. Make the typical beginner mistake with int division, so that the result is a little wrong. Do not repair it.
```

```text
Create EmptyTable in the package mistakes with a main method. A bill of 900 and friends 0. Print the share, and then print Thank you. Do not repair it, I want to see the problem.
```

```text
I run DinnerBill. I expect 312.5, but I get 312.0. What is the reason, and what is the smallest repair? Two short sentences.
```

## 2. try and catch

```text
Create AgeForm in the package trycatch with a method readAge that takes a text and returns an int. It uses Integer.parseInt in a try block. If the text is not a number, catch NumberFormatException, print Please write a number and the wrong text, and return -1. In main, call it with 25 and with twenty and print the results. At the end print Form closed.
```

```text
Create MenuPick in the package trycatch with a method order that takes a text. The menu is an array with Tea, Coffee and Juice. The text is parsed to a number, and the item at this place is printed. Use one try with two catch blocks, one for a wrong number format and one for a wrong place in the array, each with a friendly message. In main, call order with 1, with 7 and with abc.
```

```text
Create SilentShop in the package trycatch with a main method. Parse the price 12O with the letter O instead of zero, and use an empty catch block. The price stays 0. Then print the total price for 3 pieces. I want to show that an empty catch block hides the mistake.
```

```text
Look at MenuPick. Make a table of the lines that can fail. Two columns: the line, and the exception. Do not change the code.
```

## 3. finally and Closing Files

```text
Create Workshop in the package closing with a static method repair that takes a boolean broken. Print Light on. In a try block, throw an IllegalStateException with the message Machine is broken if broken is true, and print Work done if not. Catch the exception and print its message. In finally, print Light off. In main, call repair with false and with true, with an empty line between them.
```

```text
Create DiaryOld in the package closing with a main method in the old style. Open a FileWriter for diary.txt with null first, write the text Learned about files today, and close the writer in finally with another try. Catch IOException and print the message. Print Saved at the end of the first try.
```

```text
Rewrite DiaryOld as Diary in the newest Java 25 style with try with resources.
```

```text
Create a class Door in the package closing that implements AutoCloseable. The constructor takes a name and prints name opened. close prints name closed and throws no exception. Then create DoorDemo with a main method. Use one try with resources with two doors, Garden and Kitchen. Inside, print Inside the house.
```

```text
Compare DiaryOld and Diary. What is better in the new one? Three very short points.
```

## 4. Making Your Own Exceptions

```text
Create my own exception NotEnoughSeatsException in the package ownexceptions. It extends RuntimeException, has the fields wanted and free with getters, and the message Only 2 seats free, you want 5 with the real numbers. Then create Cinema in the same package with a private int freeSeats of 6 and a method book that takes a name and seats. It throws the exception if there are not enough seats. If not, it books and prints the name with the seats. In CinemaApp, Alice books 4 seats, then Thomas books 5 seats. Catch the exception, print the message, and print a tip with the number of free seats.
```

```text
Create a checked exception WrongPinException in the package ownexceptions that extends Exception and takes a message. Create Locker with a method open that takes a pin and declares throws WrongPinException. The right pin is 4821. In LockerApp, call open with 1111 without try and without throws. Do not repair it, I want to see the build error.
```

```text
Give me 5 good names for an exception when a customer cancels a hotel room too late. Put the best one first, and tell me why in one short sentence.
```

## 5. Reading a Stack Trace with Copilot

```text
Create BusRoute in the package traces with a main method. A List of the stops Station, Market and Airport. A method printStop takes the list and a place, and prints the stop at this place. Call it with 1 and with 4. Do not repair it.
```

```text
Create OrderReport in the package traces with a main method. main calls printReport, printReport calls averagePrice with a total of 900 and a list of orders that is empty, and averagePrice divides the total by the size of the list. In printReport, catch ArithmeticException and throw a new IllegalStateException with the message Report failed for Monday and the old exception as the cause. Do not repair it.
```

```text
I ran OrderReport and got java.lang.IllegalStateException: Report failed for Monday, Caused by: java.lang.ArithmeticException: / by zero at traces.OrderReport.averagePrice(OrderReport.java:21). Do not change any file. Give me the 2 most likely reasons, the most likely one first, each with the file and the line. One short line each.
```

```text
You are right. If there are no orders, averagePrice returns 0. Make the smallest possible change.
```

## 6. Using the Debugger

```text
Create WeekSteps in the package debugging with a main method. An array with the steps of 7 days: 9000, 4000, 7000, 5000, 8000, 6000, 10000. A method average adds all steps in a for loop with the place number and returns the average as a double. Put one typical beginner mistake into the loop, so that the first day is forgotten. Print the average. Full code, no comments, do not tell me the mistake.
```

```text
I stopped WeekSteps with the debugger inside the for loop, in the first round. The variable i was 1, and I expected 0. The variable total was 0. Tell me the reason, and show only the repaired line.
```

## 7. Case Study: Safe Money Transfer

```text
Before you write code: what can go wrong when I send money from one account to another? Make a table with two columns, the case and what must happen. Exactly 4 rows, very short words.
```

```text
Create in the package transfer: TransferException extends RuntimeException with a message. Account with an owner and a balance in rupees as int, with getters, and the package private methods withdraw and deposit. TransferService with a method send that takes from, to and amount. It checks these cases in this order and throws a TransferException with a clear message: the amount is not positive, both accounts are the same, the balance is too small. Only after all checks it moves the money and prints who sent how much to whom. Full code, no comments.
```

```text
Create TransferApp in the package transfer with a main method. Olivia has 5000 rupees and William has 1000. A small method trySend calls the service in a try block, catches TransferException and prints Failed with the message. Try 2000 from Olivia to William, 9000 from Olivia to William, minus 50 from William to Olivia, and 100 from Olivia to Olivia. At the end print both balances and the total of both. Full code, no comments.
```
