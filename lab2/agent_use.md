# Lab2 Agent Usage Log

This file records the prompt history and code changes related to the pizza factory implementation in Lab2.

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
