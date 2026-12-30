# Prompts of section 13: Virtual Threads

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create ManyGuests in the package guests: start 10000 virtual threads that each sleep one second, wait for all, print the number and the seconds.
```

```text
Compare one platform thread and one virtual thread only with rough numbers: memory, time to start, how many are possible on a normal laptop. A table.
```

## 2. Your First Virtual Thread

```text
Create FirstVirtual in the package guests: one virtual thread with Thread.startVirtualThread and one with Thread.ofVirtual().name("guest-1").start. Both print their name, isVirtual and isDaemon in one line. Join both.
```

```text
Show the smallest change in this line to get a virtual thread: Thread t = new Thread(task); t.start(); Only the new code.
```

## 3. Virtual or Platform Threads

```text
Create PoolOrVirtual in the package guests: 2000 tasks that each wait 100 milliseconds, once with a fixed pool with 100 threads and once with newVirtualThreadPerTaskExecutor. Print both times in milliseconds.
```

```text
I say: virtual threads make every program faster. How can I test if this is wrong? One sentence.
```

## 4. Executors with Virtual Threads

```text
Create HotelSearch in the package guests: newVirtualThreadPerTaskExecutor, 3 searches with submit for London, Pune and Leeds that return the number of free rooms after one second: 12, 7, 0. Print each city with its rooms, and the seconds at the end.
```

```text
Create GentleCaller in the package guests: 50 virtual threads call a small service with a wait of 200 milliseconds, but a Semaphore lets only 10 in at the same time. Count with AtomicInteger how many are inside and the maximum. Print the maximum and the milliseconds.
```

```text
I start 10000 virtual threads, and each one calls my database. What breaks first, and what do I do? Two short lines.
```

## 5. Common Mistakes

```text
Create WhoAmI in the package guests: with a ScopedValue of String called USER: where USER is Anita run a method greet that prints Hello and the user. After that print isBound.
```

```text
What did people write about virtual threads and synchronized for Java 21 that is not true any more in Java 25? Two short sentences.
```

## 6. Structured Concurrency

```text
Create HomePage in the package guests: with the preview of Java 25: StructuredTaskScope.open() forks loadProfile (1 second, returns Profile of Daniel) and loadOrders (2 seconds, returns 3 orders), join, then print both and the seconds.
```

```text
Create HomePageError: the same, but loadProfile throws an IllegalStateException with the text Profile not found after 500 milliseconds. loadOrders prints Orders stopped when it is interrupted. Catch StructuredTaskScope.FailedException, print the message of the cause and the seconds.
```

```text
Should I use StructuredTaskScope in my company project with Java 25? Yes or no, and one reason.
```

## 7. Case Study: Busy Server

```text
Create BusyServer in the package guests: a real com.sun.net.httpserver.HttpServer on port 8080, path /order, that waits 200 milliseconds and answers OK. The executor comes from args: pool means a fixed pool with 20 threads, everything else means virtual threads. Print Server is ready.
```

```text
Create LoadTest in the package guests: with the Java HttpClient send 500 requests to http://localhost:8080/order at the same time with sendAsync, wait for all, print the number of OK answers and the milliseconds.
```

```text
A server has 20 threads, each request waits 200 milliseconds, and 500 requests come at the same time. How long does it take until all are finished? Show the calculation in one line. And with virtual threads?
```
