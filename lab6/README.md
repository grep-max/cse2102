# Lab 6: REST endpoints (Spring Boot)

Requires Java 17 and Maven.

```
mvn test            # build + run unit tests
mvn spring-boot:run # start server on http://localhost:8081
```

Try it:
```
curl -X POST -H "Content-Type: application/json" 'http://localhost:8081/password-quality?password=Abcdefg1!x'
curl -X POST -H "Content-Type: application/json" "http://localhost:8081/email-address-valid?email=alan@ias.edu"
```

## What I did
Generated a Spring Boot project (Web + Test), added `MyRestController` from the lab handout, and
added a `/password-quality` endpoint. Password score = 1 point each for: length >= 8, lowercase,
uppercase, digit, symbol. 0-2 = Weak, 3-4 = Medium, 5 = Strong. `/email-address-valid` requires one `@`
with a `.` after it (text before the `@`, between `@` and `.`, and after the `.`). `MyRestControllerTest` (MockMvc) has 10 tests covering
all POST endpoints.

## Endpoints
| Endpoint | Method | Consumes | Parameter | Returns (HTTP 201) |
|---|---|---|---|---|
| `/` | GET | - | - | `Good day!` (200) |
| `/say-hi-back` | POST | application/json | `data` (optional) | `Echo: <data>` |
| `/password-quality` | POST | application/json | `password` | `Password quality: Weak\|Medium\|Strong` |
| `/email-address-valid` | POST | application/json | `email` | `Email check: <email> is Valid\|Invalid email address.` |
