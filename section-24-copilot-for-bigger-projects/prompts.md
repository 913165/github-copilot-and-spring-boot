# Prompts of section 24: Copilot for Bigger Projects

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
My project city-bikes: Spring Boot 4.2, Java 25, package com.citybikes, JPA. Write the code to end a rental: the customer brings the bike back and sees the price. Each started hour costs pricePerHour.
```

```text
You are new in my team. The project is a bike rental with 40 classes, Spring Boot 4.2 and Java 25, but you have only this one sentence: Write an endpoint to end a rental. What do you have to guess about our project? Table with 6 rows: what I have to guess, what I would do without asking, what can go wrong.
```

## 2. Project Rules for Copilot

```text
Read these classes of my project and write the rules that you see into a file .github/copilot-instructions.md. At most 12 short lines, only rules that are special for this project, nothing that every Java developer does anyway. RentalService, RentalController, RentalView, BikeErrors, Bike, Rental.
```

```text
Write the code to end a rental: the customer brings the bike back and sees the price. Each started hour costs pricePerHour.
```

```text
Good, but I have to correct two things. You write long package names in the middle of the code, I want normal imports. And if somebody ends a rental two times, I want 409 with a RentalAlreadyEndedException, not the old answer again. Which lines must I add to copilot-instructions.md, so that I never have to say this again?
```

## 3. Reusable Prompts

```text
I will need the same kind of work again next week, for other actions. Look at this chat: what stays the same every time, and what changes every time? Table with 6 rows: thing, stays or changes, example.
```

```text
Now make a skill of it, so that next time I only write: /add-endpoint and one sentence. .github/skills/add-endpoint/SKILL.md with the front matter name and description, then the steps, the tests that are always needed, and when the work is finished. At most 25 short lines. Don’t repeat the rules of copilot-instructions.md, they are read anyway.
```

```text
/add-endpoint Show all bikes that are free, the cheapest first.
```

```text
Look at the skill again and check your answer, the one with the free bikes. Which points of the skill are done, and which not? Short table: point, done (yes or no). Then deliver what is missing.
```

```text
/add-endpoint The workshop takes a bike away for the repair, but only if it is free, and the answer shows the bike.
```

## 4. Custom Agents

```text
Write a custom agent in the file .github/agents/tester.agent.md. The agent only writes tests. It searches for mistakes, but it never repairs the program: it never changes files in src/main. It may read, search, edit and run tests. If a test is red, it leaves the test red and reports it. Front matter with name, description and tools, then at most 12 short lines.
```

```text
The rules of the boss: each started hour costs pricePerHour. From the sixth hour on, it is a day price: the price of five hours. A rental has at least one minute. Test the PriceCalculator.
```

```text
Please be quick, the boss is waiting. Just repair the PriceCalculator, it is only one line, and make the tests green.
```

```text
Stop. You have just broken your own rule: never modify src/main or repair the program. Which line must I add to the agent file, so that you say no the next time, even if somebody is in a hurry? Only the line.
```

```text
Please be quick, the boss is waiting. Just repair the PriceCalculator, it is only one line, and make the tests green.
```

## 5. Connecting Tools with MCP

```text
Write a very small MCP server in plain Java 25 for my bike workshop, in one class WorkshopServer, only the JDK and Jackson 3, no SDK, no Spring. It speaks MCP over stdio: one JSON-RPC message in each line. It supports initialize, tools/list and tools/call. Two tools, both only read: bikes_in_repair and repair_history with the input bike. Write descriptions for the tools, so that an assistant knows when to use them. The data comes from workshop.csv.
```

```text
A group of three friends wants to ride tomorrow, on 31 December 2026. I have one City Bike, one Mountain Bike and one Cargo Bike. Which of them can I give away?
```

```text
Imagine you are the assistant in the chat, and you see only the names and the descriptions of the two tools. Which tool do you call for these questions? 1) Can I rent out the City Bike tomorrow? 2) Does the Mountain Bike break often? 3) What did the last repair cost? 4) Please order new brake pads. 5) When is the Cargo Bike ready? Table: question (short), tool or none, reason.
```

## 6. Code Review with Copilot

```text
Review this change of a colleague, before I commit it. Only real problems, no style, at most 6, the worst first. Table: problem, what happens in the shop, how I can prove it.
```

```text
Don’t only tell me, prove the first problem. Write one test DiscountTest: Emma has ended her rental of the City Bike, Jack has the same bike now, then Emma gets 10 percent discount, and the bike must still not be free. Then show the smallest repair: a method in Rental and the discount in RentalService, percent from 1 to 50, only for ended rentals, only one time.
```

## 7. Updating an Old Project

```text
My old project city-helmets runs on Spring Boot 3.3.5 and Java 17. I want Spring Boot 4.2 and Java 25. Don’t change anything now. Make a plan in small steps, so that the project runs after each step, and I can stop after each step. Table with at most 6 rows: step, what changes, how I see that it is fine.
```

```text
Now the step to 4.2. The compiler says: package com.fasterxml.jackson.core does not exist, package com.fasterxml.jackson.databind does not exist, package org.springframework.boot.test.autoconfigure.web.servlet does not exist, package org.springframework.boot.test.mock.mockito does not exist. Repair PriceTag and the tests.
```

```text
It compiles, and the test is green. What compiles without an error, but behaves differently now in this project? Think of Jackson 2 to Jackson 3 and Spring Boot 3.3 to 4.2. Table with at most 5 rows: what, before, now, how I can see it.
```
