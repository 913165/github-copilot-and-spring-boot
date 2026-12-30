# Section 24: Copilot for Bigger Projects

| Lecture | Code |
|---|---|
| 1. Introduction | [RentalController.java](city-bikes/src/main/java/com/citybikes/RentalController.java), [RentalRepository.java](city-bikes/src/main/java/com/citybikes/RentalRepository.java) |
| 2. Project Rules for Copilot | [copilot-instructions.md](city-bikes/.github/copilot-instructions.md), [tests.instructions.md](city-bikes/.github/instructions/tests.instructions.md), [RentalAlreadyEndedException.java](city-bikes/src/main/java/com/citybikes/RentalAlreadyEndedException.java), [RentalServiceTest.java](city-bikes/src/test/java/com/citybikes/RentalServiceTest.java), [RentalService.java](city-bikes/src/main/java/com/citybikes/RentalService.java), [RentalController.java](city-bikes/src/main/java/com/citybikes/RentalController.java), [RentalRepository.java](city-bikes/src/main/java/com/citybikes/RentalRepository.java), [BikeErrors.java](city-bikes/src/main/java/com/citybikes/BikeErrors.java) |
| 3. Reusable Prompts | [SKILL.md](city-bikes/.github/skills/add-endpoint/SKILL.md), [BikeView.java](city-bikes/src/main/java/com/citybikes/BikeView.java), [BikeServiceTest.java](city-bikes/src/test/java/com/citybikes/BikeServiceTest.java), [TakingABikeTest.java](city-bikes/src/test/java/com/citybikes/TakingABikeTest.java), [BikeRepository.java](city-bikes/src/main/java/com/citybikes/BikeRepository.java), [BikeService.java](city-bikes/src/main/java/com/citybikes/BikeService.java), [BikeController.java](city-bikes/src/main/java/com/citybikes/BikeController.java) |
| 4. Custom Agents | [tester.agent.md](city-bikes/.github/agents/tester.agent.md), [PriceCalculatorTest.java](city-bikes/src/test/java/com/citybikes/PriceCalculatorTest.java), [PriceCalculator.java](city-bikes/src/main/java/com/citybikes/PriceCalculator.java) |
| 5. Connecting Tools with MCP | [WorkshopServer.java](city-workshop/src/main/java/com/cityworkshop/WorkshopServer.java), [mcp.json.example](city-workshop/mcp.json.example) |
| 6. Code Review with Copilot | [DiscountTest.java](city-bikes/src/test/java/com/citybikes/DiscountTest.java), [Rental.java](city-bikes/src/main/java/com/citybikes/Rental.java), [RentalService.java](city-bikes/src/main/java/com/citybikes/RentalService.java), [RentalController.java](city-bikes/src/main/java/com/citybikes/RentalController.java) |
| 7. Updating an Old Project | [PriceTagTest.java](city-helmets-new/src/test/java/com/cityhelmets/PriceTagTest.java), [ShopInfoTest.java](city-helmets-new/src/test/java/com/cityhelmets/ShopInfoTest.java), [pom.xml](city-helmets-new/pom.xml), [PriceTag.java](city-helmets-new/src/main/java/com/cityhelmets/PriceTag.java), [HelmetControllerTest.java](city-helmets-new/src/test/java/com/cityhelmets/HelmetControllerTest.java), [ShopInfo.java](city-helmets-new/src/main/java/com/cityhelmets/ShopInfo.java) |

All prompts from the videos are in [prompts.md](prompts.md).

Four small projects. Open each of them in IntelliJ as its own project.

| Project | Lectures |
|---|---|
| `city-bikes` | 1 to 4, and 6 |
| `city-workshop` | 5, the MCP server |
| `city-helmets-old` | 7, before the update (Spring Boot 3.3, Java 17) |
| `city-helmets-new` | 7, after the update (Spring Boot 4.2, Java 25) |

**The files for Copilot** are in `city-bikes/.github`: the rules, the rules for the tests, the skill and the agent. Copilot reads them only when `city-bikes` is the open project.

The folder `city-bikes/versions` holds the older steps from the videos, with the number of the lecture. Copy a file over the class in the project, if you want to see the problem yourself.

**Lecture 5.** Run `package` in `city-workshop` first (Maven window, Lifecycle). It copies the libraries into the folder `lib`. Then open the tools button in the Copilot chat, choose to add MCP tools, and copy the text of `mcp.json.example` into the file that opens. Change the path, if your project is not in `C:/Projects`.

**Lecture 7.** The two new tests are in `city-helmets-old/new-tests`. Copy them into the test folder before you begin with the update.
