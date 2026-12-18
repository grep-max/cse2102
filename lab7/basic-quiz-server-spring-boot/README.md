# Lab 7 – Thymeleaf Space Quiz (Spring Boot)

## What I did

**Fixes**
- `ArrayQuestionsTrueFalse` kept its list in a `static` field and refilled it in every constructor call, so questions were duplicated. It now uses an instance list.
- The question counter skipped question 1, moved forward when the page was refreshed, and was shared across features. Quiz progress is now tracked per user in the session by a new `Score` model.

**Features**
- 10 true/false questions about the solar system (typos fixed).
- Right after each answer you see whether it was correct, along with the correct answer.
- A progress bar, "Question N of 10", and a running score.
- A results page with your final score, a percentage message, and a review table of every answer.
- Restart at any time. Submitting without picking an answer shows an error.
- Post/redirect/get, so refreshing the page never submits an answer twice.

**Look**
- A shared stylesheet (`src/main/resources/static/css/style.css`) with a card layout, large True/False choices, and color-coded feedback. It also works on phones.
- Still Thymeleaf + Spring Boot. Templates: `home`, `question`, `finished` (plus the original `greeting`/`result`, now styled).

## Architecture

![Architecture](architecture.drawio.png)

(`architecture.drawio` is the editable source; open it in draw.io.)

## Tests
- Unit tests (models): `src/test/java/com/example/demo/model/`
  - `ScoreTest`: tallying, percentage, correctness, answer history
  - `QuestionsTest`: `QuestionTrueFalse`, `ArrayQuestionsTrueFalse` (wrap-around, no duplicates), `GetQuestion`
  - `SimpleModelsTest`: `Count`, `MyString`, `Greeting`
- Functional tests (MockMvc, full Spring context): `src/test/java/com/example/demo/controller/QuizFunctionalTest.java`
  - home page, first question, correct and wrong answers, missing answer, finishing the quiz, restart

```bash
mvn test
```

## How to run
Requires Java 17 and Maven.

```bash
mvn spring-boot:run
```

Then open http://localhost:8080 and click **Start quiz**.
