# Prompts of section 4: Java from the Beginning

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 2. Variables and Data Types

```text
Create MovieTicket.java in the src folder. Make four variables: customer is Meera, seats is 2, price is 180.50, and paid is true. Print each one with a label. Then change seats to 3 and print seats again. Keep it simple for a beginner, with only the main method. Then compile it, run it, and show me the output.
```

## 3. Operators and Calculations

```text
Create ShopBill.java in the src folder. 3 notebooks cost 40 rupees each, and a pen costs 25 rupees. Print the notebook cost, the total, and the total after a 20 rupee discount. Then Arjun and Emma share the bill: print the share and the remainder using int, and then the exact share using double. Keep it simple for a beginner, with only the main method. Then compile it, run it, and show me the output.
```

## 4. Taking Input from the User

```text
Create CabFare.java in the src folder. Use Scanner to ask the passenger's name, and then the distance in whole kilometres. The fare is 18 rupees for each kilometre. Print the name and the fare in one line. Keep it simple for a beginner, with only the main method. Then compile it, run it with David and 12 kilometres, and show me the output.
```

## 5. Decisions with if and else

```text
Create DeliveryCharge.java in the src folder. Use Scanner to ask for the order amount in whole rupees. If the amount is 500 or more, delivery is free. If it is 200 or more, delivery is 30 rupees. Otherwise, it is 50 rupees. Print the delivery charge and the total to pay. Keep it simple for a beginner, with only the main method. Then compile it, run it with 650, 320 and 120, and show me the output.
```

## 6. Fixing Copilot's Mistakes

```text
In BusFare.java, a child of age 12 should pay half fare, 20 rupees. But the program prints 40 rupees. Find the mistake, fix only that line, and tell me in one short sentence what was wrong. Then compile it, run it, and show me the output.
```

## 7. Switch

```text
Create PhoneMenu.java in the src folder. Use Scanner to ask the customer to press a number. Use a switch with arrows. For 1, print: Your balance is Rs. 250. For 2, print: Recharge is done. For 3, print: Calling our team. For any other number, print: Wrong choice, please try again. Keep it simple for a beginner, with only the main method. Then compile it, run it with 1, 3 and 9, and show me the output.
```

```text
Quiz me on this program. Ask me one short question at a time, with three choices. Wait for my answer, then tell me if I am right, in one short sentence. Do not change the code.
```

```text
Next question. Make it a little harder.
```

## 8. Loops

```text
Create SavingsPlan.java in the src folder. Emma saves 500 rupees every month. Use a for loop to print the month number and her total savings, for 6 months. Keep it simple for a beginner, with only the main method. Then compile it, run it, and show me the output.
```

```text
Create ShopCounter.java in the src folder. The cashier enters item prices in whole rupees, one by one. Use a while loop. If the price is 0, stop with break. If the price is negative, print Wrong price, and skip it with continue. Count the items, add up the total, and remember the highest price. After the loop, print all three. Keep it simple for a beginner, with only the main method. Then compile it, run it with 120, -5, 80, 250 and 0, and show me the output.
```

```text
Make a trace table for the while loop, with the inputs 120, -5, 80, 250 and 0. One row for every round. Show the round, the price, the item count, the total and the highest price. Do not change the code.
```

## 9. Methods

```text
Create ParkingFee.java in the src folder. Write a method calculateFee that takes the hours and returns the fee. Parking is 20 rupees for one hour. In the main method, call it for 2 hours, 5 hours and 8 hours, and print each fee. Keep it simple for a beginner. Then compile it, run it, and show me the output.
```

```text
I want a shop bill program, BillMaker.java, made of small methods. Do not write code yet. First ask me three short questions about what I want, one at a time, with three choices each. Wait for my answers, and then write it. Keep it simple for a beginner, with no arrays or lists.
```

```text
Make it shorter and simpler. Let printItem print one item and return its total, so that the main method becomes short. Use println in place of printf. Keep the same items and the 5 percent tax. Then compile it, run it, and show me the output.
```

## 10. Arrays

```text
Create StepCounter.java in the src folder. Keep Emma's steps for 7 days in an int array: 4200, 6800, 5100, 9300, 7600, 3900, 7900. Use one loop to find the total and the highest. Then print the total, the average and the highest. Keep it simple for a beginner, with only the main method. Then compile it, run it, and show me the output.
```

```text
Create SeatBooking.java in the src folder, for a small cinema with 3 rows and 5 seats in each row. Use a two dimensional boolean array. Write a method bookSeat that takes the row number and the seat number, and a method printSeats that shows X for a booked seat and O for a free seat. People count from 1. In the main method, book row 1 seat 2 and row 3 seat 5, and then print the seats. Keep it simple for a beginner. Then compile it, run it, and show me the output.
```

```text
Now act as a strict tester. Try to break this program. Do not change the code. Try three bad bookings, run them, and show me the results in a small table with three columns: what I tried, what happened, and is it a problem.
```

```text
Good. You missed one: booking the same seat twice. Now fix bookSeat. If the row or the seat does not exist, print: No such seat. If the seat is already booked, print: Already booked. Otherwise book it, and print: Seat booked. In the main method, also try row 4 seat 1, and row 1 seat 2 again. Then compile it, run it, and show me the output.
```

## 11. Working with Text

```text
Create NameTag.java in the src folder. A customer typed her name with extra spaces, like this: "  emma brown  ". Remove the extra spaces around it. Then print the length, print the name in capital letters, print only the first name, and print the initials with dots, like E.B. Keep it simple for a beginner, with only the main method. Then compile it, run it, and show me the output.
```

```text
Create PasswordCheck.java in the src folder. Write a method checkPassword that takes a String password and returns a String message. A good password has 8 or more characters, no spaces, at least one capital letter and at least one digit. Use a loop to look at every character. If something is wrong, return a short message that says what is wrong. If all is good, return Strong password. In the main method, test it with rain7, monsoon2026, Blue Moon 77 and Monsoon2026, and print each result. Keep it simple for a beginner. Then compile it, run it, and show me the output.
```

```text
Explain the checkPassword method to me in simple Hindi, in three short lines. Keep the Java words in English. Do not change the code.
```

```text
Now the same in simple Spanish.
```

## 12. Case Study: Shop Billing

```text
Create StationeryShop.java, a billing program for a small stationery shop in India. We will build it in small steps. This is step 1 only. Keep the items in two arrays: Notebook 60, Pen 15, Geometry Box 120 and Crayons 80 rupees. Write a method showMenu that prints every item with its number, starting from 1, and its price. In the main method, ask for the customer name, print a welcome line, and call showMenu. Keep it simple for a beginner, no comments.
```

```text
Good. Now step 2 only. After the menu, use a loop to ask for an item number and then the quantity. Item number 0 means finish. Keep the total of the whole bill. Add a method lineTotal that takes the item number and the quantity and returns the amount for that line. After each item, print the item name, the quantity and the amount. At the end print the total.
```

```text
Good. Now step 3 only. After the loop, ask for the member card: gold, silver or none. The customer may type it in any case and with extra spaces. Add a method discountPercent that uses the new arrow switch to return 10 for gold, 5 for silver and 0 for anything else. Then print the total, the discount in rupees and the amount to pay.
```

```text
Act as a strict but friendly Java teacher. Give this program a score out of 10. Then tell me the three things that stop it from getting 10, one short line each. I am a beginner, so use simple words. Do not change the code.
```

```text
Fix only number 1. Add one small method readNumber that takes the scanner and the question, and asks again until the customer types a whole number. Do not use try and catch. Use it for the item number and the quantity. Then give me the new score in one line.
```
