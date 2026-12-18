# Lab2 / Lab3 Agent Usage Log

This file records the prompt history and code changes for the pizza factory. Lab 3 started as a copy of Lab 2, so the Lab 2 history is kept below, and the Lab 3 (Maven) work is at the end under "Lab 3 Session: Maven conversion".

## Original implementation

The project started with a simple pizza factory and store design:

- Pizza interface/abstract base with methods:
  - prepare()
  - bake()
  - cut()
  - box()
- CheesePizza concrete class
- PizzaFactory that creates different pizza types
- PizzaStore that orders pizzas through the factory

The original work included a factory pattern where a `PizzaFactory` returned concrete pizza types such as Cheese, Greek, Pepperoni, and GlutenFree.

## Prompt history and changes made

### 1. Package mismatch fix
Prompt:
- "The declared package "" does not match the expected package "Lab2""

Action taken:
- Added `package Lab2;` declarations to Java files so they matched the folder structure.
- Corrected invalid switch syntax in the factory.
- Added the missing methods to `CheesePizza` to implement the `Pizza` interface.

Result:
- The Lab2 Java sources compiled successfully with:
  - `javac Lab2/*.java`

### 2. Adding the remaining concrete pizzas
Prompt:
- "implement GreekPizza, PepperoniPizza, and GlutenFreePizza.java similar to CheesePizza"

Action taken:
- Created `GreekPizza.java`
- Created `PepperoniPizza.java`
- Created `GlutenFreePizza.java`
- Each one implemented the required pizza lifecycle methods: `prepare()`, `bake()`, `cut()`, and `box()`.

### 3. Runtime classpath/package explanation
Prompt:
- "why is package required if the base dir for all files is now Lab2"

Action taken:
- Explained that the folder name alone does not define Java's package.
- Clarified that `package Lab2;` must match the directory structure.

### 4. PizzaStore runtime fix
Prompt:
- "Error: Could not find or load main class PizzaStore"

Action taken:
- Fixed `PizzaStore` by initializing the factory inside the constructor.
- Verified runtime with:
  - `java -cp . Lab2.PizzaStore`

### 5. Remove packaging
Prompt:
- "could we remove the packaging?"
- "lets remove it"

Action taken:
- Removed package declarations from the Lab2 source files.
- Simplified the project to the default package so Java could run with basic commands like:
  - `javac *.java`
  - `java PizzaStore`

### 6. JUnit setup in the course structure
Prompt:
- "place unittests per instructions in u"
- "create basic junit4 tests inside u directory that call our c java and confirms that PizzaStore, PizzaFactory, etc. all work correctly and illustrate liskov."
- "dont add a package to c - only U"

Action taken:
- Created a JUnit 4 test file in `Lab2/u`.
- Kept the production code in `Lab2/c` without package declarations.
- Added tests for:
  - factory returns cheese pizza
  - factory returns Greek pizza
  - factory returns Pepperoni pizza
  - factory returns GlutenFree pizza
  - unknown pizza type returns null
  - PizzaStore orders a pizza through the factory
  - Liskov substitution through the `Pizza` base type

Notes:
- The production code remained in the default package to keep the simple terminal workflow easy.
- The tests were kept under the `u` folder to match the course pattern, but Java required correct classpath handling because the production classes were not in the same package as the tests.

## Final state

The Lab2 project includes:

- pizza classes in `Lab2/c`
- JUnit 4 tests in `Lab2/u`
- a default-package, simple Java design for the pizza factory and store
- a Liskov-based substitution pattern where different pizza types are all treated as `Pizza`

## Important project note

The project works most reliably when compiled and run with explicit classpath commands rather than relying on the raw shell glob expansion of `javac *` when folders like `c` and `u` are involved.

## Session: testing completion and documentation

AI system: Claude Code (Anthropic, model Claude Opus 5.5)

Prompt:
- "Finish all requirements related to LAB-02 vis a vis testing. Additionally, if lab is fully implemented, create the lab report and readme .md per the pdf, and additionally append your additions to the agent_use.md"

Action taken (all AI-generated):
- Copied `junit-4.13.2.jar` and `hamcrest-core-1.3.jar` from the course `week02` folder into `Lab2/lib/`, so the project builds and tests on its own.
- Deleted the stale compiled `.class` files from `c/`. Builds now go to a separate `bin/` directory.
- Rewrote `u/PizzaFactoryTests.java`. The original 7 tests are kept, and 14 new ones bring the total to 21:
  - `@Before`/`@After` setup that creates the factory and captures/restores `System.out`
  - `makePizza(Pizza)` helper: a client that only knows the base type (Liskov)
  - Factory edge cases: case-insensitive input, `null`, empty string, untrimmed or alternate spellings (`" cheese "`, `"gluten-free"`, `"peperoni"`), new instance on every call
  - Store: orders every type, returns `null` for unknown or `null` orders, `main()` prints the full 16-line scenario
  - Lifecycle tests: each pizza (and the base `Pizza`) prints `Preparing/Baking/Cutting/Boxing <name>` in order
  - `liskovEverySubtypeHonorsBaseContract`: the base type and all subtypes run through the same client and follow the same four-step contract
- Created `README.md` with the layout and the build, run, test, and clean commands.
- Created `LAB_REPORT.md` with the five sections the handout requires, plus an explanation of the `System.out` capture technique, which was not covered in class.
- No changes were made to the production code in `c/`.

Result:
- `java -cp bin:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar org.junit.runner.JUnitCore PizzaFactoryTests` gives `OK (21 tests)`.
- `java -cp bin PizzaStore` runs the store scenario.

## Lab 3 Session: Maven conversion

AI system: Claude Code (Anthropic, model Claude Opus 5.5)

Lab 3 was created by hand with `cp -r Lab2 Lab3`. All of the work below was done inside `Lab3`.

### 1. Put Lab 2 into Maven
Prompt:
- The Lab 3 handout (put Lab 2 into Maven; build with `mvn clean compile` and test with `mvn test` using JUnit 4)
- "For now just do CLI for maven, all work in Lab3, Lab3 is just a cp -r Lab2 Lab3."

Action taken (AI-generated):
- Installed the Maven CLI with `brew install maven` (Maven 3.10.0).
- Moved the source from `c/` to `src/main/java/` and the tests from `u/` to `src/test/java/`, the standard Maven layout.
- Deleted `lib/`. JUnit is now a Maven dependency instead of a bundled jar.
- Created `pom.xml` with:
  - `junit:junit:4.13.2` in `test` scope
  - `maven.compiler.release` set to 17
  - pinned `maven-compiler-plugin` and `maven-surefire-plugin` versions
  - `exec-maven-plugin` with `mainClass` `PizzaStore`, so `mvn exec:java` runs the store
- No changes were made to the Java source or the tests.

Result:
- `mvn clean compile` gives `BUILD SUCCESS`.
- `mvn test` gives `Tests run: 21, Failures: 0, Errors: 0, Skipped: 0`.
- `mvn -q exec:java` prints the 16-line store scenario.

### 2. Documentation
Prompt:
- "Update README.md and LAB_REPORT.md in Lab3 for the Maven setup."

Action taken (AI-generated):
- Rewrote `README.md` with the new layout and the Maven build, test, run, package, and clean commands.
- Rewrote `LAB_REPORT.md` as the short description of the Lab 3 work.

### 3. POM size question and cleanup
Prompts:
- "why is our pom file so lengthy? Is it all necessary or is it verbose?"
- "how about just change the file to exclude the xmlns/xsi:schemaLocation stuff"

Action taken:
- Explained which `pom.xml` parts are required, which protect against older Maven versions, and which are optional.
- Removed the `xmlns` / `xsi:schemaLocation` attributes, so the file now opens with a plain `<project>` tag.
- Re-ran `mvn clean compile` and `mvn test`. Both still pass, with 21 tests.

### 4. This log
Prompt:
- "update the agent_use.md"

Action taken:
- Added this Lab 3 section.
