# Prompts of section 26: Next Steps

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Job Interview Questions

```text
You are a friendly but strict interviewer for a junior Spring Boot job. Interview me about my own project, a pet hotel. BookingService.book is @Transactional, it locks the room row with PESSIMISTIC_WRITE, then it checks the overlap, then it saves. Ask one question at a time and wait for my answer. After my answer: one sentence what was good, one sentence what was missing, then one deeper question. No lists, no code. Begin.
```

```text
We use a lock, so it works.
```

```text
Next topic: now ask me the question about @Transactional that most candidates get wrong, with my BookingService.
```

```text
It begins when book starts, and it ends with the commit when book is finished. And the annotation is on the method, so it doesn’t matter who calls it, there is always a transaction.
```

```text
Stop the interview for a moment. I don’t believe you, prove it. Write one small test class SelfCallTest with an own little service inside: inner() is @Transactional and returns whether a real transaction is active, outer() is not transactional and only calls inner(). Two tests: a call from outside has a transaction, a call from the same class has none.
```

```text
Last thing. The interviewer says: tell me about your project. Which three facts from this chat must I say in the first 60 seconds, and which question do I invite with each of them? Table with 3 rows: what I say, the question that comes next. Very short cells.
```

## 2. Thank You

```text
I have finished a course: Java, Spring Boot and GitHub Copilot, with a pet hotel as the last project. Make a plan for my next 30 days, with 30 minutes a day. After every week I must have something that I can show to somebody. And in one of the weeks I work without you, tell me which one and why. Table with 4 rows: week, what I do, what I can show. Very short cells, then one sentence about the week without you.
```
