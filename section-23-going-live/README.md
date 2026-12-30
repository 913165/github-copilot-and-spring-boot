# Section 23: Going Live

| Lecture | Code |
|---|---|
| 1. Introduction | [PriceList.java](city-shop-price-list/src/main/java/com/cityshop/PriceList.java), [prices.csv](city-shop-price-list/src/main/resources/prices.csv) |
| 2. Logging | [OrderService.java](city-shop-logging/src/main/java/com/cityshop/OrderService.java), [application.properties](city-shop-logging/src/main/resources/application.properties) |
| 3. Health and Metrics | [OrderService.java](city-shop-health/src/main/java/com/cityshop/OrderService.java), [application.properties](city-shop-health/src/main/resources/application.properties), [pom.xml](city-shop-health/pom.xml), [MailServerHealth.java](city-shop-health/src/main/java/com/cityshop/MailServerHealth.java), [OrderMetrics.java](city-shop-health/src/main/java/com/cityshop/OrderMetrics.java) |
| 4. API Documentation | [OrderController.java](city-shop-docs/src/main/java/com/cityshop/OrderController.java), [NewOrder.java](city-shop-docs/src/main/java/com/cityshop/NewOrder.java), [pom.xml](city-shop-docs/pom.xml), [ApiInfo.java](city-shop-docs/src/main/java/com/cityshop/ApiInfo.java), [application-prod.properties](city-shop-docs/src/main/resources/application-prod.properties) |
| 5. Secrets and Settings | [application.properties](city-shop-live/src/main/resources/application.properties), [MailSettings.java](city-shop-live/src/main/java/com/cityshop/MailSettings.java), [MailConfiguration.java](city-shop-live/src/main/java/com/cityshop/MailConfiguration.java), [application-dev.properties](city-shop-live/src/main/resources/application-dev.properties), [application-prod.properties](city-shop-live/src/main/resources/application-prod.properties) |
| 6. Packing the App with Docker | [OrderService.java](city-shop-live/src/main/java/com/cityshop/OrderService.java), [Dockerfile](city-shop-live/Dockerfile), [.dockerignore](city-shop-live/.dockerignore) |
| 7. Docker Compose | [compose.yaml](city-shop-live/compose.yaml), [.env.example](city-shop-live/.env.example) |
| 8. Builds with GitHub Actions | [OrderService.java](city-shop-live/src/main/java/com/cityshop/OrderService.java), [build.yml](city-shop-live/.github/workflows/build.yml), [OrderServiceTest.java](city-shop-live/src/test/java/com/cityshop/OrderServiceTest.java) |
| 9. Putting the App on the Cloud | [application.properties](city-shop-live/src/main/resources/application.properties), [Dockerfile](city-shop-live/Dockerfile) |

All prompts from the videos are in [prompts.md](prompts.md).

Five small projects. Open each of them in IntelliJ as its own project. All of them use the port 8080, so start only one at a time.

| Project | Lectures |
|---|---|
| `city-shop-price-list` | 1 |
| `city-shop-logging` | 2 |
| `city-shop-health` | 3 |
| `city-shop-docs` | 4 |
| `city-shop-live` | 5 to 9 |

**Lectures 6 and 7 need Docker Desktop.** Go into the folder `city-shop-live` and make the jar first (in IntelliJ: Maven window, Lifecycle, `package`). Then:

```text
docker build -t city-shop .
docker run -d --name shop -p 8080:8080 city-shop
```

For lecture 7, copy `.env.example` to `.env`, write your own passwords into it, and start both boxes with `docker compose up -d`. The file `.env` never goes into Git.

`Dockerfile` is the last version with the AOT cache (lecture 9). `Dockerfile.simple` is the version of lecture 6.

**Lecture 8.** GitHub finds a workflow only in the folder `.github/workflows` at the top of a repository. So put `city-shop-live` into its own repository. The workflow uses the Maven wrapper (`mvnw`). A project from Spring Initializr has it already. If the build says `./mvnw: Permission denied`, run this once, and push again:

```text
git update-index --chmod=+x mvnw
```

The versions in the folders `only-on-my-computer` and `versions` are the older steps from the videos.
