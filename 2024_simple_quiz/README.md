# Lab 8: React Quiz with Scoring — 3D Platformer Edition

The quiz is a small low-res 3D platformer built with three.js. Each question shows
a row of colored answer platforms across a gap. Jump onto the right one.

- **Correct platform**: +1 point, next question.
- **Wrong platform** or **falling off**: no point, next question.
- After the last question you land in the **results arena**: a glass floor you can
  run and jump around on. Your score is shown on screen, and a board for every
  question (your answer and the right answer, green or red) lies under the glass.
  Press **R** to play again (the random question is rolled again).

**Controls:** Arrow keys / WASD to move, Space to jump.

## What I did

1. **Scoring in a controller.** `src/controller/ScoreController.js` holds one answer
   per question and computes the score from those answers, so nothing is double
   counted. When the game ends, it writes the final score into the model
   (`src/model/MyState.js`).
2. **Fixed the model.** `MyState.zeroScore()` called `setScore` without `this` and
   would crash. Added `setCount` / `getCount`.
3. **Turned the quiz into a 3D platformer** (`src/game/Game.js`). The scene renders
   at 320×180 and is scaled up with pixelated filtering for an 8-bit look. It uses
   flat-colored boxes, a blob shadow under the player, and pixel-style HUD text.
4. **Added a page: the results arena** described above.
5. **Questions.** Added 6 new questions (9 total). The square-root question is
   random: it picks n from 4 to 10 and asks for the square root of n², with shuffled
   choices (`src/model/questions.js`).
6. **Pure game logic** (`src/game/logic.js`). Movement, gravity, jumping, landing and
   falling don't depend on three.js, so they can be tested without a browser.

## Tests

- `src/model/MyState.test.js`: unit tests for the model.
- `src/model/questions.test.js`: unit tests for the question set and the random
  sqrt question (range 4–10, correct answer is always right, no duplicate choices).
- `src/controller/ScoreController.test.js`: unit tests for the controller, plus
  functional tests of controller and model together.
- `src/game/logic.test.js`: unit tests for the physics, plus functional tests that
  simulate a player walking and jumping onto the correct answer, onto a wrong answer,
  and falling off, then check the score in the controller and model.

## Project layout

```
src/
  App.js                          creates the controller and the game
  game/Game.js                    three.js scene, HUD, question levels, results arena
  game/logic.js                   physics + level layout (pure JS)
  controller/ScoreController.js   scoring logic
  model/MyState.js                holds the final score
  model/questions.js              builds the question list (random sqrt question)
  model/basic_questions.json      the questions
```

## How to run

Requires Node.js 18 or newer.

```bash
npm install
npm start
```

Then open http://localhost:3000.

## How to run the tests

```bash
npm test -- --watchAll=false
```

All 26 tests should pass.
