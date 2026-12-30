# Prompts of section 10: Multithreading

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create ThreadInfo in the package threads that prints the name of the current thread and how many processors the computer has for Java.
```

```text
Create SlowBreakfast: a static method makeTea that takes 2 seconds and prints Tea is ready, and makeToast that takes 3 seconds and prints Toast is ready. Main calls one after the other and prints how many seconds it took.
```

```text
Create FastBreakfast: the same two methods, but tea and toast each run in their own thread. Main starts both, waits for both, and prints how many seconds it took.
```

```text
Two threads: tea waits 2 seconds and prints Tea is ready, toast waits 3 seconds and prints Toast is ready. Main starts both, joins both and prints the seconds. Show it as a table: second 0 to 3, tea, toast, main.
```

## 2. Your First Thread

```text
Create FirstThread: a thread with the name kitchen that prints Cutting vegetables 1 to 3 with its thread name in front, and at the same time main prints Laying the table 1 to 3 with its thread name in front. A break of 300 milliseconds after each line.
```

```text
Create RunMistake: a thread with the name kitchen that prints its thread name. Main calls run() instead of start(). Do not repair it, I want to see the mistake.
```

```text
A thread kitchen prints Cutting vegetables 1, 2, 3 and main prints Laying the table 1, 2, 3 at the same time. Which order is always sure, and which order can change? Two lines.
```

## 3. sleep and join

```text
Create PhotoSaver: a thread saves 3 photos, 500 milliseconds each, and prints Photo 1 saved and so on. Main starts it and directly prints All photos are saved. No join, do not repair it, I want to see the mistake.
```

```text
Now change PhotoSaver: main waits for the thread, but for a maximum of 5 seconds, with join and a Duration, and uses the boolean result to print All photos are saved or Still working.
```

```text
Create AlarmClock: a thread prints Ring! every 500 milliseconds until it is interrupted, then it prints Alarm off. Main waits 1800 milliseconds and interrupts it.
```

```text
PhotoSaver starts a thread, then calls saver.join(Duration.ofSeconds(5)), then prints a message. What happens if I delete the line with join? One line.
```

## 4. Race Conditions

```text
Create LikeCounter with a private int likes, a method add that does likes++ and a method get, no main. And LikeDemo with a main method: two threads, each calls add 100000 times on the same LikeCounter. Wait for both and print Expected 200000 and the real number. No protection, do not repair it, I want to see the problem.
```

```text
Look at your LikeCounter. Two threads call add at the same time. Show me as a table with 4 steps how one like gets lost: step, thread A, thread B, likes in memory. Very short words.
```

## 5. synchronized and Locks

```text
Now change only LikeCounter and repair it with synchronized.
```

```text
Now a version of LikeCounter with a ReentrantLock, lock and unlock with finally.
```

```text
In this class: private int seats = 5; private final String city = "Pune"; public void book(String name) { int before = seats; seats--; } which data is shared by all threads, and which is dangerous? One line for each of the four: seats, city, name, before.
```

## 6. Deadlocks

```text
Create Account as a small class with id and balance as int, no main. And MoneyTransfer with a static method transfer(Account from, Account to, int amount) that locks first from, then sleeps 100 milliseconds, then locks to, and moves the money. In main, thread one sends from account 1 to account 2, and thread two sends from account 2 to account 1 at the same time. At the end print Done. This gives a deadlock, do not repair it, I want to see it.
```

```text
This is a part of my thread dump: "Thread-0": waiting to lock monitor (a threads.Account), which is held by "Thread-1". "Thread-1": waiting to lock monitor (a threads.Account), which is held by "Thread-0". at threads.MoneyTransfer.transfer(MoneyTransfer.java:9). What is wrong, who waits for whom, and how do I repair it? Three short lines.
```

```text
Now repair only the method transfer: always lock the account with the smaller id first.
```

## 7. volatile and Atomic Values

```text
Create MusicPlayer: a static boolean playing = true without volatile. A thread runs an empty loop while playing is true, then prints Music stopped. Main waits one second, sets playing to false and prints Stop pressed. Do not repair it, I want to see the problem.
```

```text
Now add volatile to playing.
```

```text
Create VisitorCounter with an AtomicInteger: 3 threads each count 1000 visitors with incrementAndGet, main waits for all and prints the number.
```

```text
When do I use volatile, AtomicInteger, synchronized? Write three rules that start with If.
```

## 8. Case Study: Ticket Booking

```text
Create TicketOffice, no main: 5 seats left as int and a method book(String name) that checks if there is a seat, sleeps 10 milliseconds, takes one seat and prints the name and the seats left, or prints the name and sold out. No protection. And BookingApp with a main method: 8 customers with these names book at the same time, each in one thread: Asha, Ben, Chloe, Dev, Ella, Farhan, Grace, Harish. Main waits for all and prints Seats left and the number.
```

```text
My class TicketOffice in the package threads has 5 seats, a method book(String name) and a method getSeats(). Without protection, 8 customers at the same time sometimes sell too many seats. Create StressTest in the same package with a main method: 100 rounds, each round has a new TicketOffice and 8 threads that call book. Count in how many rounds getSeats is not 0 at the end, and print only Wrong rounds: and the number. Shorter than 35 lines, no comments.
```

```text
Now repair TicketOffice with synchronized.
```
