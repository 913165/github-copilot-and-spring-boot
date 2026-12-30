# Prompts of section 6: Collections

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create ArrayParty in the package party with a main method. A String array with the size 3 for the guests Neha, James and Arjun, one line for each guest. Then put a fourth guest, Emma, into place 3. Do not make the array bigger, I want to see the problem. Print the number of guests with a short label. No comments.
```

```text
Now create PartyPlan in the same package with collections. A List of the guests Neha, James, Arjun and Emma. A Set of their cities, where Mumbai is added two times and London one time. A Map with the table number of Neha, 4, and James, 7. Print the number of guests, the second guest, the number of cities and the table of James, each with a short label. No comments.
```

```text
Give me a small exercise with a List. Do not show the code. Give me only one hint at a time, and wait for my answer.
```

## 2. Lists

```text
Create Playlist in the package lists with a main method. A List of songs with Sunrise, Rainy Day and Highway. Print the list. Then insert Festival Night at place 1, change Highway to Long Highway with its place, and remove Rainy Day by its name. After each step print the list. At the end print the first song, the place of Festival Night, and if the list contains Sunrise, each with a short label. No comments.
```

```text
Create a record Song in the package lists with a title and seconds. Then create PlaylistReport in the same package. A method total takes a List of Song and returns all seconds. A method longest takes the list and returns the longest song. In main, make a list with ArrayList and add Sunrise 180, Rainy Day 245 and Highway 210. Print the number of songs, the total time in minutes and seconds like 10 min 35 sec, and the title of the longest song. Use normal for each loops, no streams. No comments.
```

```text
Create ListTraps in the package lists with a main method and two traps, so that I can see them. First, a list of marks with 10, 20 and 30 as Integer. Call remove(1) and print the list, then call remove with Integer.valueOf(30) and print the list. Second, a list of days made with List.of("Monday", "Tuesday"), and then add Sunday to it. Do not repair it. No comments.
```

```text
Look at PlaylistReport again. Write the one best prompt that would have given me exactly this program. Maximum four short sentences. Only the prompt, nothing else.
```

## 3. Sets

```text
Create TicketGate in the package sets with a main method. A Set of used tickets with HashSet. The scans T5, T2, T9, T2 and T5 come from a String array. For each scan, use the result of add. If the ticket is new, print Welcome with the ticket. If not, print that the ticket was already used. At the end print the number of guests.
```

```text
Create ThreeOrders in the package sets with a main method. A List of the cities Pune, Delhi, Agra, Mumbai and Delhi. Put them into a HashSet, a LinkedHashSet and a TreeSet, and print the three sets, each with a short label.
```

```text
Create Clubs in the package sets with a main method. A set chess with Meera, Oliver and Kabir. A set music with Oliver, Kabir and Grace. Print who is in both clubs, who is only in chess, and all members. Use retainAll, removeAll and addAll on copies, and TreeSet.
```

```text
Create StampAlbum in the package sets. Inside it a small static class PlainStamp with country and year and a constructor, without equals, and a record Stamp with country and year. In main, put two equal PlainStamp objects, India 1994, into one Set, and two equal Stamp records into another Set. Print the size of both sets with a short label.
```

```text
Look at TicketGate again. Play a game with me. Show me only the for loop with one hidden mistake that you put in. Do not tell me where it is. Wait for my answer.
```

## 4. Maps

```text
Create FruitStock in the package maps with a main method. A Map with the stock of a fruit shop: Mango 40, Apple 25, Banana 60. Sell 5 Mango, so put the new number. Remove Banana. Print the map, the stock of Apple, if there is Grapes, and the stock of Grapes with getOrDefault and 0, each with a short label.
```

```text
Create IceCreamVotes in the package maps with a main method. The votes Chocolate, Mango, Vanilla, Mango, Chocolate and Mango come from a String array. Count the votes with a Map and merge. Then go through the entries with a for each loop and print each flavour with its votes.
```

```text
Create CityGroups in the package maps with a main method. A TreeMap from the city to a List of names. Add Aarav to Mumbai, Lucy to London, Sneha to Mumbai and Harry to London with a small method add that uses computeIfAbsent. Print each city with its names.
```

```text
Create MissingKey in the package maps with a main method. A Map with the stock Mango 40. Read the stock of Grapes into a normal int variable and print it. Do not repair it, I want to see the problem.
```

```text
Look at IceCreamVotes. Show me two other ways to count one vote without merge. One with getOrDefault, and one with if and containsKey. Then make a table with the three ways, and for each way how many lines it has and how easy it is to read. Very short words.
```

## 5. Looping and Removing Safely

```text
Create ShoppingLoop in the package looping with a main method. A list of Milk, Bread and Eggs. Print all items in three ways: with a normal for loop and the place number starting from 1, with a for each loop, and with the forEach method.
```

```text
Create ExpiredFood in the package looping with a record Food with name and daysLeft inside the class. A list with Milk -1, Bread 3, Curd -2 and Cheese 10. In a for each loop, remove the food from the list if daysLeft is less than 0. Then print the list. Do not repair it, I want to see the problem.
```

```text
Now change ExpiredFood. Use removeIf instead of the loop.
```

```text
Create TaskCleaner in the package looping with a main method. A list of tasks: done: call bank, buy fruits, done: pay rent, book train. Use an Iterator. If the task starts with done:, print Removed with the task and remove it with the iterator. At the end print the list.
```

```text
I will explain TaskCleaner in my own words. 1. The iterator goes to each task, one after the other. 2. It removes every task that starts with buy. 3. next removes the task from the list. For each number write right or wrong, and one very short reason.
```

## 6. Sorting and Comparing

```text
Create PriceSort in the package sorting with a main method. A list of prices 450, 99, 1200 and 300, and a list of names Ravi, Alice, Zoya and Ben. Sort the prices up and print them, sort them down with Comparator.reverseOrder and print them, sort the names and print them.
```

```text
Create a record Player in the package sorting with name, runs and age. Then create PlayerRanking in the same package. A list with Rohan 540 runs age 31, Tom 610 runs age 28, Arjun 540 runs age 24 and Sam 480 runs age 35. Sort by runs from high to low, and for the same runs by the younger age first. Use Comparator.comparing methods with method references. Print a numbered ranking with name, runs and age.
```

```text
Create a record Book in the package sorting with title and pages that implements Comparable, so that books are sorted by pages. Then create BookShelf in the same package with three books, sort them with Collections.sort and print the titles with pages.
```

```text
Create SortTrap in the package sorting. Make a list with two Player objects and call Collections.sort with it. Do not repair it, I want to see the problem.
```

```text
In PlayerRanking, for the same runs, I want the older player first. Make the smallest possible change. Show only the changed line, and tell me in one short sentence what you changed.
```

## 7. Queues and Stacks

```text
Create CoffeeQueue in the package queues with a main method. A Queue with ArrayDeque. Priya, John and Isha stand in the line. Print who is next with peek. Then serve everybody with a while loop and poll, and print the name and how many people still wait. At the end call poll one more time and print the result.
```

```text
Create UndoText in the package queues with a main method. A Deque as a stack with ArrayDeque. Push the actions typed Hello, made it bold and changed colour. Then undo two times with pop and print each one. At the end print what is on top with peek.
```

```text
Create Hospital in the package queues with a record Patient with name and level inside the class. A PriorityQueue where the smallest level comes first. Add Anil 3, Grace 1, Leela 2. Then call the patients one by one and print the name and the level.
```

```text
You are a friendly job interviewer. Ask me one short question about Queue and Deque in Java. Only the question. Wait for my answer.
```

```text
A Queue adds at the end and takes from the front. A Deque can add and take on both sides. Now give me marks out of 5, and tell me one thing that I can add, in one short sentence.
```

## 8. Generics

```text
Create OldBox in the package generics without generics. A field item with the type Object, and the methods put and get. In main, put the number 500 into the box, then get it as a String with a cast and print it. Do not repair it, I want to see the problem.
```

```text
Create a class Box<T> in the package generics with a private item, put and get. Then create BoxDemo in the same package. One box for a String with Gold ring, and one box for an Integer with 500. Get both without a cast and print them.
```

```text
Create a record Pair<A, B> in the package generics with first and second. Then create PairDemo in the same package. One pair with Kavya and 91, one pair with Edward and true. Print the first and the second of both pairs.
```

```text
Create Tools in the package generics with two generic static methods. printAll takes a List of T and prints each item with a dash in front. last takes a List of T and returns the last item. In main, call both methods with a list of the cities Goa and Oslo, and with a list of the numbers 7, 8, 9.
```

```text
Create Totals in the package generics with a static method sum that takes a List<? extends Number> and returns a double. In main, call it with a list of the Integer values 10, 20, 30 and with a list of the Double values 1.5, 2.5. Print both results.
```

```text
Explain this error to a 10 year old child, in three short sentences: java.lang.ClassCastException: class java.lang.Integer cannot be cast to class java.lang.String. Use a box and toys as the picture.
```

## 9. Choosing the Right Collection

```text
Create SpeedTest in the package choosing with a main method. Fill an ArrayList and a HashSet with the numbers from 0 to 199999. Then ask both 20000 times with contains if the number 199999 is inside. Measure the time in milliseconds with System.nanoTime for each one, and print both times with a short label.
```

```text
Create ClosedList in the package choosing with a class Team inside. Team has a private list of members, an add method, and a method getMembers that returns List.copyOf of the members. In main, add Farhan and Chloe, get the members, print them, and then try to add Hacker to the list that you got.
```

```text
I want to store the last 5 pages that a user has visited in a browser. Which Java collection do I need? Do not give me the answer. Ask me exactly 4 yes or no questions, one short line each, that help me to choose.
```

## 10. Case Study: Contact Book

```text
We build a contact book in the package contacts. Do it in three small steps. After each step, stop and wait until I write next. Step 1: a record Contact with name, phone and city. Step 2: a class ContactBook that keeps the contacts in a TreeMap with the name as the key, with add, find and remove. Step 3: groups by city and the last seen contacts. For now, do only step 1.
```

```text
Next. Now do step 2. The method add returns false if the name is already there. The method find returns the contact, or null if there is nobody. The method remove returns true if somebody was removed.
```

```text
Next. Now do step 3. In ContactBook, find also puts the name on top of a Deque of the last seen names, no name twice, and not more than 3. Add getLastSeen, which returns a copy as a List. Add groupByCity, which returns a TreeMap from the city to a List of names. Then create ContactApp in the same package with a main method. Add Diya 98200 Mumbai, Jack 77100 London, Vikram 98330 Mumbai and Olivia 77450 London. Try to add Diya again and print the result. Find Jack, Diya, Vikram, Jack and Olivia. Print the phone of Jack, the last seen names, and the groups. Show the full ContactBook.
```
