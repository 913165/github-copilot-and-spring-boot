# Section 13: Virtual Threads

| Lecture | Code |
|---|---|
| 1. Introduction | [ManyGuests.java](src/guests/ManyGuests.java) |
| 2. Your First Virtual Thread | [FirstVirtual.java](src/guests/FirstVirtual.java) |
| 3. Virtual or Platform Threads | [PoolOrVirtual.java](src/guests/PoolOrVirtual.java) |
| 4. Executors with Virtual Threads | [HotelSearch.java](src/guests/HotelSearch.java), [GentleCaller.java](src/guests/GentleCaller.java) |
| 5. Common Mistakes | [WhoAmI.java](src/guests/WhoAmI.java) |
| 6. Structured Concurrency | [HomePage.java](preview/src/guests/HomePage.java), [HomePageError.java](preview/src/guests/HomePageError.java) |
| 7. Case Study: Busy Server | [BusyServer.java](src/guests/BusyServer.java), [LoadTest.java](src/guests/LoadTest.java) |

All prompts from the videos are in [prompts.md](prompts.md).

`preview/` holds two programs with Structured Concurrency. This is still a preview feature in Java 25, so run them from a terminal:

```
java --enable-preview --source 25 preview/src/guests/HomePage.java
```
