# Section 20: Security

| Lecture | Code |
|---|---|
| 1. Introduction | [pom.xml](clinic-security/pom.xml), [VisitController.java](clinic-security/src/main/java/com/cityclinic/VisitController.java) |
| 2. Your First Login | [SecurityConfig.java](clinic-security/src/main/java/com/cityclinic/SecurityConfig.java), [application.properties](clinic-security/src/main/resources/application.properties) |
| 3. Users and Passwords in the Database | [V2__create_app_user.sql](clinic-security/src/main/resources/db/migration/V2__create_app_user.sql), [application.properties](clinic-security/src/main/resources/application.properties), [SecurityConfig.java](clinic-security/src/main/java/com/cityclinic/SecurityConfig.java), [AppUser.java](clinic-security/src/main/java/com/cityclinic/AppUser.java), [AppUserRepository.java](clinic-security/src/main/java/com/cityclinic/AppUserRepository.java), [ClinicUsers.java](clinic-security/src/main/java/com/cityclinic/ClinicUsers.java), [StaffData.java](clinic-security/src/main/java/com/cityclinic/StaffData.java) |
| 4. Roles and Permissions | [SecurityConfig.java](clinic-security/src/main/java/com/cityclinic/SecurityConfig.java), [VisitController.java](clinic-security/src/main/java/com/cityclinic/VisitController.java), [PermissionTest.java](clinic-security/src/test/java/com/cityclinic/PermissionTest.java) |
| 5. Tokens with JWT | [pom.xml](city-shop-token/pom.xml), [SecurityConfig.java](city-shop-token/src/main/java/com/cityshop/SecurityConfig.java), [TokenController.java](city-shop-token/src/main/java/com/cityshop/TokenController.java), [application.properties](city-shop-token/src/main/resources/application.properties), [TokenAttackTest.java](city-shop-token/src/test/java/com/cityshop/TokenAttackTest.java), [lara.json](city-shop-token/requests/lara.json) |
| 6. Login with Google or GitHub | [pom.xml](city-shop-github-login/pom.xml), [application.properties](city-shop-github-login/src/main/resources/application.properties), [SecurityConfig.java](city-shop-github-login/src/main/java/com/cityshop/SecurityConfig.java), [MeController.java](city-shop-github-login/src/main/java/com/cityshop/MeController.java), [MeControllerTest.java](city-shop-github-login/src/test/java/com/cityshop/MeControllerTest.java) |
| 7. CORS and CSRF | [SecurityConfig.java](city-shop-cors/src/main/java/com/cityshop/SecurityConfig.java), [mirror.json](city-shop-cors/requests/mirror.json) |
| 8. Common Security Mistakes | [OrderController.java](city-shop-orders/src/main/java/com/cityshop/OrderController.java), [application.properties](city-shop-orders/src/main/resources/application.properties), [ring.json](city-shop-orders/requests/ring.json) |
| 9. Case Study: Secure Bank API | [SecurityConfig.java](bank/src/main/java/com/citybank/SecurityConfig.java), [application.properties](bank/src/main/resources/application.properties), [BankAttackTest.java](bank/src/test/java/com/citybank/BankAttackTest.java), [AccountRepository.java](bank/src/main/java/com/citybank/AccountRepository.java), [pay.json](bank/requests/pay.json), [Account.java](bank/src/main/java/com/citybank/Account.java), [TransferRequest.java](bank/src/main/java/com/citybank/TransferRequest.java), [BankService.java](bank/src/main/java/com/citybank/BankService.java), [BankController.java](bank/src/main/java/com/citybank/BankController.java) |

All prompts from the videos are in [prompts.md](prompts.md).

Six small projects. Open each of them in IntelliJ as its own project.

| Project | Lectures | Environment variables |
|---|---|---|
| `clinic-security` | 1 to 4 | `CLINIC_PASSWORD_EMILY`, `CLINIC_PASSWORD_BRIAN` |
| `city-shop-token` | 5 | `SHOP_PASSWORD_LARA`, `SHOP_JWT_SECRET` |
| `city-shop-github-login` | 6 | `GITHUB_CLIENT_ID`, `GITHUB_CLIENT_SECRET`, `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET` |
| `city-shop-cors` | 7 | `SHOP_PASSWORD_ADAM` |
| `city-shop-orders` | 8 | `SHOP_PASSWORD_SONIA`, `SHOP_PASSWORD_TOM` |
| `bank` | 9 | `BANK_JWT_SECRET`, `BANK_PASSWORD_VICTOR`, `BANK_PASSWORD_CLAIRE`, `BANK_PASSWORD_NINA` |

There is no password in the code. So a program only starts, when its environment variables are set. In IntelliJ: Run, Edit Configurations, Environment variables. Choose your own values. A `JWT_SECRET` needs 32 characters or more. The tests bring their own values.

Here you find the last version of every file. The old class with the four holes from lecture 8 is in `city-shop-orders/old`.
