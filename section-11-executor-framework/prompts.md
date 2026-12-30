# Prompts of section 11: Executor Framework

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
Create OrderKitchen in the package pools: a fixed thread pool with 3 threads and 6 orders. Each order takes one second and prints Order 1 cooked by and the thread name. At the end print how many seconds it took. Use try with resources.
```

```text
Create PoolReuse: a cached thread pool, submit 3 tasks that print their thread name, wait 500 milliseconds, submit 3 more. I want to see that threads are used again.
```

## 2. Thread Pools

```text
Create FullQueue: a ThreadPoolExecutor with 1 thread and a queue for only 2 tasks (ArrayBlockingQueue). Submit 5 tasks that take one second and print Task 1 done and so on. Catch the RejectedExecutionException for each submit and print Task 4 rejected.
```

```text
Now change FullQueue: use CallerRunsPolicy, and print also the thread name for each task.
```

```text
A ThreadPoolExecutor has 1 thread and a queue for 2 tasks. I submit 5 long tasks. Show a table: submit, running, in the queue, rejected.
```

## 3. Callable and Future

```text
Create ExamCheck: a Callable returns the points of an exam after one second. Submit it for Manish 78 and for Olivia 91, print Waiting, then get both results from the Future and print them.
```

```text
Create FutureError: a Callable that throws an IllegalStateException with the text Page is missing. Submit it, sleep 500 milliseconds, print Nothing happened?, then call get. Catch the ExecutionException and print the message of the cause.
```

```text
Create AllResults: invokeAll with 3 callables that return the price of a hotel after 1, 2 and 3 seconds: 4200, 3900, 5100. Print all prices and the cheapest one and how many seconds it took.
```

```text
In this code: var a = pool.submit(check(78)); var b = pool.submit(check(91)); System.out.println("Waiting"); a.get(); b.get(); which lines have to wait, and which do not? Two lines.
```

## 4. Choosing the Right Pool

```text
Create PoolSizeTest: 20 tasks that only wait 200 milliseconds. Measure the time for pools with 1, 5 and 20 threads and print it in milliseconds.
```

```text
Create CpuTest: 40 tasks that each count the prime numbers up to 200000 in a simple way. Measure the time in milliseconds for a pool with 1 thread, with as many threads as processors, and with 100 threads.
```

```text
I have these 4 programs: resize 10000 photos, send 5000 emails, make a backup every night at 2, and answer 10 chat customers at the same time. Give me a table: program, pool, reason. One row for each, very short words.
```

## 5. Scheduled Tasks

```text
Create Reminder: a ScheduledExecutorService prints Drink water after 1 second, and every second Tick, first after 1 second. Main stops everything after 3.5 seconds with shutdownNow. No try with resources here.
```

```text
Create SilentStop: scheduleAtFixedRate every 500 milliseconds prints Check 1, Check 2, and at the third time throws an IllegalStateException. Main waits 3 seconds, prints Main is finished and shuts down. Do not catch the exception, I want to see that the schedule stops silently.
```

```text
Now put a try and catch around the whole task, and print Problem: and the exception.
```

```text
scheduleAtFixedRate(task, 10, 60, TimeUnit.MINUTES) starts at 9:00. Give me the first four times when it runs. And with scheduleWithFixedDelay, when the task takes 5 minutes?
```

## 6. Shutting Down Safely

```text
Create NeverEnds: a fixed thread pool with 2 threads, one task prints Work is done, main prints Main is finished. No shutdown and no try with resources. Do not repair it, I want to see that the program does not stop.
```

```text
Create CleanStop: a pool with 1 thread and 4 tasks of one second that print Job 1 done and so on. The tasks stop when they are interrupted. Main calls shutdown, waits 2.5 seconds with awaitTermination, and if it is not finished, calls shutdownNow and prints how many jobs never started.
```

```text
A program calls submit on a fixed pool with 2 threads and then main ends without shutdown. What is still running, and why does the program not stop? Two lines.
```

## 7. Case Study: Invoice Maker

```text
Create a record Order with customer and amount as int, no main. And InvoiceMaker with a method makeInvoice(Order order) that takes 500 milliseconds and returns a String like INV Kavita Rs 1200, and throws an IllegalArgumentException with the text Amount is missing for and the customer when the amount is 0. And InvoiceApp with a main method: 6 orders: Kavita 1200, Oliver 850, Sanjay 0, Lucy 2300, Mohan 640, Peter 1990. A fixed pool with 3 threads. Submit all, then print each invoice or Problem: and the message. At the end print invoices made, problems, and the time in milliseconds.
```

```text
What must stay the same when I make my program faster with a thread pool? A checklist with 4 points.
```
