# Prompts of section 5: Classes and Objects

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create GymMembers.java for a small gym. Keep the data in two arrays: names with Kavya, Daniel and Arun, and months left with 12, 3 and 6. In the main method, print each member on one line, like Kavya has 12 months left. Keep it simple for a beginner, no comments.
```

```text
Now sort only the names array from A to Z with Arrays.sort before printing. Do not touch the months array.
```

```text
A gym has members and trainers. A member has a name and a plan. A member can check in, and can renew the plan. A trainer has a name and a skill. A trainer can guide a member. Find the Java classes in this story. For each class, give me one line with its data and one line with its actions. Use simple words for a beginner. Do not write any code.
```

## 2. Your First Class and Object

```text
Create a class TravelCard in TravelCard.java for a metro travel card. It has two fields, owner and balance in rupees. It has a method recharge that adds money, a method ride that takes the fare away only if there is enough balance and otherwise prints Not enough balance, and a method show that prints the owner and the balance. No constructor, no private and no getters yet. Then create CardDemo.java with the main method. Make two cards, one for Meera and one for Jack. Recharge Meera with 200 and Jack with 50. Both take a ride of 60. Then show both cards. Keep it simple for a beginner, no comments.
```

```text
Now create SameCard.java with a main method. Make one card for Meera and recharge it with 200. Then write TravelCard spare = meera. Take a ride of 60 with spare. At the end, show meera and then show spare.
```

```text
Draw a small text picture of SameCard at the end of the program. Show each variable, and an arrow to the object it points to, with the values inside the object. Use only simple boxes and arrows, and keep it under 36 characters wide.
```

```text
Now create CardBox.java with a main method. Make an array of 3 TravelCard objects, but do not create the cards. Then call recharge with 100 on the first one. I want my students to see the error. Tell me in one short line why it fails.
```

## 3. Constructors

```text
Add a constructor to TravelCard that takes the owner and the balance. Then create CardShop.java with a main method. Create a card for Riya with 500 rupees and a card for Tom with 100 rupees, each in one line, and show both. No private and no getters yet. Keep it simple for a beginner, no comments.
```

```text
Do not change any code yet. Tell me what will break in my project because of this new constructor. Give one short line for each file, then the reason in one line, then the smallest fix in one line. Use simple words.
```

```text
Good. Now add that second constructor with no values to TravelCard. It should use this(...) to call the first constructor with the owner Guest and a balance of 0.
```

```text
I use Java 25. Now add a third constructor that takes only the owner. On the first line, clean the name with trim and save it in a variable. On the next line, call this(...) with the clean name and a welcome balance of 50. In CardShop, also create a card for "  Neha  " with this constructor and show it.
```

## 4. Private Data, Getters and Setters

```text
Create PrepaidMeter.java for a prepaid electricity meter at home. It has two private fields, owner and units. The constructor takes only the owner, and the units start at 0. Write a getter for owner and a getter for units. Write a setter only for the owner, because a new tenant can come. It must refuse a blank name and print Name cannot be blank. Do not write a setter for units. A method recharge takes rupees, refuses zero or less and prints Wrong amount, and adds one unit for every 8 rupees. A method use takes the units used, and prints Not enough units if there are not enough. Then create MeterDemo.java. Make a meter for Grace, recharge 800, use 30 units, try to recharge -500, then change the owner to Ishaan, and print the owner and the units. Keep it simple for a beginner, no comments.
```

```text
Create WaterTank.java for a building. It has a name and litres. It can fill and drain. No comments.
```

## 5. static and final

```text
Create Token.java for a token machine in a bank. It has a public static final constant BANK with the value Lotus Bank. It has a private static field count that starts at 0 and is shared by all tokens. It has a private final field number and a private final field name. The constructor takes the name, adds one to count, and saves that count as the number. A method show prints the bank, the number and the name in one line. A static method getCount returns the count. Then create TokenDemo.java. Make tokens for Asha, Peter and Nisha, show each one, and print the total number of tokens with Token.getCount(). Keep it simple for a beginner, no comments.
```

```text
I love cricket. Explain the static field count, the final field number and the constant BANK from this code using a cricket match. One short line for each. Use simple words. Do not write any code.
```

## 6. Inheritance

```text
Create Room.java for a hotel. It has a protected field guest and a private field price for one night, and a constructor for both. A method bill takes the nights and returns price multiplied by nights. A method show takes the nights and prints the guest and the bill in rupees. Then create DeluxeRoom.java that extends Room. Its constructor takes guest and price and calls super. It has a private static final constant BREAKFAST with 300 rupees for one night. It overrides bill with @Override, and uses super.bill(nights) plus the breakfast for all nights. It has its own method bookPool that takes a time and prints that the guest booked the pool at that time. Then create HotelDemo.java. Rohan takes a normal room for 2000 rupees and Emily takes a deluxe room for 3000 rupees, both for 2 nights. Show both, and Emily books the pool at 7 am. Keep it simple for a beginner, no comments.
```

```text
I plan to write class Guest extends Room, so the guest can use the room price. Do not agree with me quickly. Be a strict critic of my design. Is it a good idea? Answer in three short lines: your verdict, the reason, and what I should write in its place. Use simple words. Do not write full code.
```

## 7. Polymorphism

```text
Create Performer.java for a stage show. It has a protected field name and a constructor. A method perform prints that the performer comes on the stage. A method fee returns 1000. Then create Singer.java that extends Performer. It overrides perform to print that the name sings a song, and fee to return 5000. Then create Magician.java that extends Performer. It overrides perform to print that the name shows a magic trick, and fee to return 3000. It has its own method showRabbit that prints that the name pulls a rabbit from the hat. Then create StageShow.java. Make a Performer array with a Singer Kavya and a Magician Oliver. Use one for-each loop to call perform on each one and add the fee to a total. Print the total in rupees after the loop. Use @Override. Keep it simple for a beginner, no comments.
```

```text
Create Dancer.java that extends Performer. It overrides perform to print that the name dances, and fee to return 4000. Then add a Dancer Nina to the array in StageShow.java. Do not change the loop.
```

```text
In the loop of StageShow.java, after perform, check if the performer is a Magician and then call showRabbit. Use instanceof with a pattern variable, so I do not need a cast.
```

```text
Act as the Java computer that runs my StageShow loop. Speak as I. Take one turn of the loop at a time. In one short line for each turn, tell me which real object you see, and which perform method you choose. Use simple words. Do not write any code.
```

## 8. Interfaces and Abstract Classes

```text
Create Chargeable.java, an interface with one method charge that takes the minutes. Then create Vehicle.java, an abstract class with a protected field owner and a constructor. It has a ready method park that prints that the owner parks at the station, and an abstract method start. Then create ElectricScooter.java that extends Vehicle and implements Chargeable. start prints that the scooter of the owner starts without any sound. charge prints that the scooter of the owner charges for the minutes. Then create Phone.java that is not a vehicle and only implements Chargeable. It has a private field owner and a constructor. charge prints that the phone of the owner charges for the minutes. Then create ChargingStation.java. Make an ElectricScooter for Meera and a Phone for David. The scooter parks first. Then put both in a Chargeable array and use one for-each loop to charge each one for 30 minutes. After the loop, the scooter starts. Use @Override. Keep it simple for a beginner, no comments.
```

```text
Add a default method showFull to Chargeable.java. It prints Battery is full. In ChargingStation.java, call it in the loop after charge. Do not change ElectricScooter and Phone.
```

```text
Should Chargeable be an interface or an abstract class? Let two experts debate it. Expert A is for the interface. Expert B is for the abstract class. Each one speaks one short line about my scooter and phone. Then a judge gives the final decision in one short line. Use simple words. Do not write any code.
```

## 9. Enums

```text
Create OrderStatus.java, an enum for a food delivery app. The values are PLACED, COOKING, ON_THE_WAY and DELIVERED. Each value keeps the minutes left: 40, 25, 10 and 0. Use a private final field, a constructor and a getter. Then create FoodOrder.java with a private customer and a private status. A new order starts as PLACED. It has a setter for the status. A method message uses a switch expression with arrows on the status, without default, and returns a short friendly text for each value. A method show prints the customer, the message and the minutes left in one line. Then create OrderDemo.java. Ananya has an order that is COOKING and James has an order that is ON_THE_WAY. Show both. Then print all values of OrderStatus with a for-each loop. Keep it simple for a beginner, no comments.
```

```text
I added PACKED(15) between COOKING and ON_THE_WAY in OrderStatus.java. Now the switch in FoodOrder.java does not build. Fix it.
```

```text
Test me with a fill in the blanks exercise. Take my OrderStatus enum with only PLACED and DELIVERED, and replace three important words with ___1___, ___2___ and ___3___. Show only the code with the blanks. Do not tell me the answers. Wait for my three words, then check them.
```

```text
class, private, final. Check my answers in one short line for each. If one is wrong, give me only a hint.
```

## 10. Records

```text
Create Parcel.java, a record for a courier shop. It has a sender, a receiver and the weight kg as a whole number. It has one method price that returns kg multiplied by 60. Then create ParcelDemo.java. Make a parcel called first from Kabir to Olivia with 2 kg, and a parcel called copy with the same values. Print the first parcel directly. Then print only its receiver. Then print the price in rupees. Then print if first equals copy, with the text Same parcel. Keep it simple for a beginner, no comments.
```

```text
The shop takes parcels from 1 to 50 kg only. Add this check to Parcel.java with a compact constructor. If the weight is wrong, throw an IllegalArgumentException with the text Weight must be 1 to 50 kg.
```

```text
I need test data for my Parcel record. Copy the style of this example: new Parcel("Kabir", "Olivia", 2). Give me four more lines in the same style. Use one Indian and one English name in each line. Two must work, and they must be exactly at the limits. Two must fail. After each line write only works or fails.
```

## 11. Packages and Clean Projects

```text
Create a small bakery project with three packages. In com.sweetcorner.model create a public record Cake with a name and a price in whole rupees. In com.sweetcorner.service create a class BillService. It has a method total that takes a Cake and a count, and returns price multiplied by count. If the count is 3 or more, take 10 percent off. In com.sweetcorner.app create BakeryApp with the main method. Neha buys 2 mango cakes for 500 rupees each. Thomas buys 3 chocolate cakes for 600 rupees each. Print the name of the customer and the total in rupees for both. Use the correct package and import lines. Keep it simple for a beginner, no comments.
```

```text
The bakery wants home delivery for 50 rupees. Give me only a short plan here in the chat. Which files will you add or change, and in which package? Maximum four steps, one short line for each step. Use simple words. No code, and do not create any files.
```

```text
Good plan. Build it.
```

## 12. Case Study: Library Desk

```text
Here is the story of my library desk project. A library has books and magazines. A member can borrow an item. A borrowed item cannot go to another member. The late fee for one day is 5 rupees for a book and 2 rupees for a magazine. Only a book can be renewed. Turn this story into a checklist of five short checks that I can test later. One short line for each, with numbers. Use simple words. Do not write any code.
```

```text
The checklist is good. First create only the package com.citylibrary.model with six small files. An enum ItemStatus with AVAILABLE and BORROWED. A record Member with a name. An interface Renewable with one method renew. An abstract class LibraryItem with a private final title and a private status that starts as AVAILABLE. It has getters, a setter for the status, and an abstract method lateFee that takes the days. Then Book extends LibraryItem and implements Renewable. Its late fee is 5 rupees for one day, and renew prints that the title is renewed for 7 days. Then Magazine extends LibraryItem, and its late fee is 2 rupees for one day. Use @Override. Keep it simple for a beginner, no comments.
```

```text
Now create LibraryDesk in the package com.citylibrary.service. A method lend takes an item and a member. If the item is already borrowed, say sorry to the member with the title of the item. If not, change the status and print who borrows what. A method renew takes an item. If it is Renewable, renew it. If not, print that the title cannot be renewed. Use instanceof with a pattern variable. A method takeBack takes an item and the late days. It makes the item available again and prints the title and the late fee in rupees. Then create LibraryApp in the package com.citylibrary.app. There is a book Java Made Easy and a magazine Tech Today. Aditi borrows the book. Daniel asks for the same book, and then he borrows the magazine. Renew both items. Then both items come back 3 days late. Keep it simple for a beginner, no comments.
```

```text
Now check my code with the five checks of the checklist. For each number write done or missing, and the name of the class that does it, in one very short line. Then write one more line that starts with Forgotten: and tells one case that my checklist forgot. Use simple words. Do not write any code.
```

```text
Good point. When an item comes back early, the late days are negative. Then the fee must be 0. Fix only the takeBack method in LibraryDesk.
```
