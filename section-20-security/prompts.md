# Prompts of section 20: Security

These are the prompts from the videos. Paste them into Copilot in IntelliJ. Your answer can look a little different, and that is normal.

## 1. Introduction

```text
You stand in front of my clinic program, and you want to steal or break something. Only a table, 5 rows, short words: what you do, what you get, what stops you.
```

```text
Add Spring Security to the clinic: the starter for the program, and the starter for the tests.
```

## 2. Your First Login

```text
Write SecurityConfig for the clinic, with form login and http basic. The start page is open, everything else needs a login. Two users in the memory: lucy and dev, with the passwords from the settings clinic.password.lucy and clinic.password.dev. Do not switch off CSRF. Do not write a password into the code. Do not use old methods like and() or authorizeRequests. Do not open anything that I have not named.
```

## 3. Users and Passwords in the Database

```text
Move the users into the database. V2__create_app_user.sql with username (unique), password and role, the entity AppUser, AppUserRepository, a UserDetailsService in the class ClinicUsers, and SecurityConfig with BCrypt (no more users in the memory). StaffData creates meera (DOCTOR) and brian (RECEPTION) at the first start, with passwords from the settings.
```

```text
Find every secret in my project that a stranger can read: application.properties, README.md, SmsSender.java, LoginLog.java. Only a table: where, what is wrong, what do I do. Then one Git command that shows me, if the old database password is still in the old commits.
```

## 4. Roles and Permissions

```text
The permissions of my clinic. A doctor sees only his own list of visits (his username is the doctor in the request). The reception sees all lists, books visits and cancels visits. A doctor can not book and not cancel. Use @EnableMethodSecurity and @PreAuthorize in VisitController.
```

```text
Here is my permission table. Write PermissionTest from it, one @ParameterizedTest with @CsvSource, one row for each line. nobody, list of meera: 401. meera, list of meera: 200. meera, list of carter: 403. brian, list of meera: 200. meera, cancel visit 1: 403. brian, cancel visit 1: 204.
```

## 5. Tokens with JWT

```text
Login with a token (JWT) for the mobile app of the shop. POST /login with username and password gives back a token, valid for 15 minutes, signed with HS256, the secret comes from the settings. POST /login and GET /products are open, everything else needs a token, no session. One user lara. Use only Spring Security, no other library. A wrong password gives 401.
```

```text
Now you are a forger. You want to create a product without a real login. Write TokenAttackTest, one test method for each attack: a good token gives 201. No token; the token of lara, but the role becomes ADMIN; an expired token; a token signed with another key; a token without a signature (alg none): these five must give 401.
```

## 6. Login with Google or GitHub

```text
Login with GitHub and with Google. The settings for application.properties (the ids and the secrets come from environment variables), SecurityConfig (the start page is open, everything else needs a login, only oauth2Login), and MeController: GET /me gives back name, email and provider of the logged in person. GitHub and Google use different attributes, and the email can be missing.
```

```text
My program sends the browser to this address. Explain each part in maximum 6 words, only a table: https://github.com/login/oauth/authorize?response_type=code&client_id=city-shop-demo&scope=read:user&state=u2fufA76QL...&redirect_uri=http://localhost:8080/login/oauth2/code/github&code_challenge=k3Yd... Then one sentence: GitHub says redirect_uri mismatch, what do I check?
```

```text
Write MeControllerTest with @WebMvcTest and oauth2Login() from spring-security-test, without calling GitHub or Google. 3 tests: a GitHub person without a name gets the login as the name; a Google person with name and email; nobody is logged in, then the answer sends the browser to the login.
```

## 7. CORS and CSRF

```text
The website of my shop runs on http://localhost:3000, my program runs on http://localhost:8080, and the browser blocks the website. Write SecurityConfig with CORS: only this one address, only GET and POST, with cookies.
```

```text
My POST gives 403, and on the internet everybody writes csrf.disable(). I want to do it, too. Argue against me. Then a table with 4 rows: who calls my program, does the browser send the login by itself, can I switch CSRF off? The callers: my website with a session cookie, a mobile app with a token, another server with a token, a tool like curl with http basic.
```

## 8. Common Security Mistakes

```text
Here is OrderController, it is still running. Customer A is sonia, customer B is tom, both have a login. You are tom, and you repeat every request of sonia. Only a table, 4 rows, short words: what tom sends, what tom gets, the repair in 3 to 5 words.
```

```text
OrderController with JdbcClient, quick and simple. The customers log in. GET /orders/{id} gives one order, GET /orders/search?word= finds orders by a part of the product name, PUT /orders/{id}/address changes the address (the body is the new address as text).
```

## 9. Case Study: Secure Bank API

```text
The bank. 1. A customer sees only his own accounts, a foreign account answers 404. 2. A teller sees every account, but can not send money. 3. A customer sends money only from his own account. 4. The amount is from 1 to 50000 rupees. 5. Never more than the balance (409). 6. Two transfers at the same moment must not break rule 5 (lock both accounts, always in the same order). GET /accounts/{id}, POST /transfers (204).
```

```text
You are the red team. You do not see the code, only the rules: login with a token. A customer sees only his own account. Money only from his own account, 1 to 50000 rupees, never more than the balance. A teller sees everything, but can not send money. A table with 7 attacks, the most dangerous first: what I try, what must happen.
```

```text
My red team has a list of attacks. Write BankAttackTest for it, one test method for each attack. For attack 2: ten transfers of 1000 rupees at the same moment with a balance of 5000, exactly 5 get 204, 5 get 409, the balance is 0. Before each test, vikram has 5000 rupees and claire has 800.
```
