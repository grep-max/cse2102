# Lab 3 Report – Basic Maven (Pizza Factory)
Maxwell Fetterman (with Claude & VSCode Agents, per agent_use.md)

## Objective

Move the Lab 2 Pizza Factory into Maven, so the project is built with `mvn clean compile` and its JUnit 4 unit tests run with `mvn test`.

## What I did

1. **Copied Lab 2.** Started from `cp -r Lab2 Lab3`, so the Java code and tests are the same as Lab 2.
2. **Switched to the standard Maven layout.** Moved the source from `c/` to `src/main/java/` and the tests from `u/` to `src/test/java/`. Maven finds both folders by convention, so no extra path settings are needed.
3. **Removed the bundled jars.** Deleted `lib/` (`junit-4.13.2.jar`, `hamcrest-core-1.3.jar`). JUnit is now declared once in `pom.xml` and Maven downloads it, along with hamcrest, which JUnit pulls in automatically.
4. **Wrote `pom.xml`:**
   - Coordinates `edu.uconn.cse2102:pizza-factory:1.0-SNAPSHOT`, packaged as a jar.
   - `junit:junit:4.13.2` with `test` scope, so it is used only when compiling and running tests.
   - `maven.compiler.release` set to 17.
   - Pinned versions of `maven-compiler-plugin` and `maven-surefire-plugin` (the test runner), so the build is the same on every machine.
   - `exec-maven-plugin` with `mainClass` set to `PizzaStore`, so `mvn exec:java` runs the program.
5. **Built and tested.** `mvn clean compile` succeeds, and `mvn test` runs all 21 tests in `PizzaFactoryTests` with 0 failures. Surefire picks up the test class automatically because its name ends in `Tests`.

## Unit tests

The 21 JUnit 4 tests from Lab 2 carried over unchanged:

- **Factory:** each type name returns the right pizza class; edge cases (mixed case, `null`, empty, unknown, and misspelled names); every call returns a new object.
- **Store:** orders every type through its factory, returns `null` for bad orders, and `main()` prints exactly 16 lines.
- **Lifecycle and Liskov:** `System.out` is captured to check that each pizza prints `Preparing`, `Baking`, `Cutting`, `Boxing` in order, and that every subtype can replace the base `Pizza`.

## Notes

- The code stays in the default package, as in Lab 2. Maven handles this fine; a real project would use a named package such as `edu.uconn.pizza`.
- Maven makes the build reproducible: no hand-written `javac` classpaths, no jars in the repository, and one command for each step.

## AI usage

AI tools were used. The prompt history is in `agent_use.md`.
