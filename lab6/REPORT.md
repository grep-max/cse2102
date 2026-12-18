# Lab 6 Report

## What I did
Generated a Spring Boot project (Web + Test), added `MyRestController` from the lab handout, and
added a `/password-quality` endpoint. Password score = 1 point each for: length >= 8, lowercase,
uppercase, digit, symbol. 0-2 = Weak, 3-4 = Medium, 5 = Strong. `/email-address-valid` requires one `@`
with a `.` after it (text before the `@`, between `@` and `.`, and after the `.`).
`MyRestControllerTest` (MockMvc) has 10 tests covering all POST endpoints.

## Endpoints
| Endpoint | Method | Consumes | Parameter | Returns (HTTP 201) |
|---|---|---|---|---|
| `/` | GET | - | - | `Good day!` (200) |
| `/say-hi-back` | POST | application/json | `data` (optional) | `Echo: <data>` |
| `/password-quality` | POST | application/json | `password` | `Password quality: Weak\|Medium\|Strong` |
| `/email-address-valid` | POST | application/json | `email` | `Email check: <email> is Valid\|Invalid email address.` |

## Notes and limitations
The handout's original email check only tested that the address contained an `@` and a `.` anywhere,
so `alan.ias@edu` was accepted even though the dot comes before the `@`. I replaced it with a single
regular expression that enforces the order and rejects an empty part, and added tests for the
dot-before-`@` and dot-right-after-`@` cases. This is still a basic check, not full email validation
(it does not follow RFC 5322, so unusual but legal addresses may be rejected). Both the password and
the email are sent as query parameters, as in the handout; in a real system the password should go in
the request body over HTTPS, since query strings end up in logs.
