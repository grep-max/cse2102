# Lab 2 Report – Factory Pattern (Pizza Factory)
Maxwell Fetterman (with Claude & VSCode Agents (per agent_use.md)
## 1. Objective

Build a pizza factory in Java using the Factory pattern and run it from a pizza store, with an interesting scenario for running the factory. The store must own the factory, every pizza must support `prepare()`, `bake()`, `cut()`, and `box()`, the design must illustrate the Liskov Substitution Principle, and the work must be checked with JUnit 4 unit tests kept in a separate directory from the source.

## 2. Design and architecture

The code is split into two directories: `c/` for the source and `u/` for the unit tests.

| Class | Role |
|---|---|
| `Pizza` | Base type. Defines the four lifecycle methods with default behavior. |
| `CheesePizza`, `GreekPizza`, `PepperoniPizza`, `GlutenFreePizza` | Concrete products. Each overrides all four lifecycle methods. |
| `PizzaFactory` | Creator. `getPizza(String type)` maps a type name to a new concrete `Pizza`. |
| `PizzaStore` | Client. Holds a private `PizzaFactory` (composition) and exposes `OrderPizza(String)`. `main()` runs the scenario. |

Flow: `PizzaStore.OrderPizza("greek")` → `PizzaFactory.getPizza("greek")` → `new GreekPizza()` returned as `Pizza` → caller runs `prepare → bake → cut → box`.

The store never names a concrete pizza class. Only the factory does, so adding a new pizza touches one new class and one `case` in the factory. The store and its callers stay unchanged.

## 3. Implementation details

- **Simple Factory pattern.** `PizzaFactory` holds all object creation in a single `switch` on the lower-cased type name. The input is case-insensitive (`"Greek"` and `"GREEK"` both work). `null`, empty, or unknown names return `null`.
- **Composition.** `PizzaStore` *has a* `PizzaFactory`, created in its constructor, as the lab requires.
- **Liskov Substitution Principle.** The factory's return type is `Pizza`, and all client code (the store's `main` and the tests' `makePizza(Pizza)` helper) works only against `Pizza`. Every subtype can stand in for the base type without breaking that code. Each one runs the same four steps in the same order and adds no preconditions or exceptions.
- **Default package.** The source uses the default package so it can be built with plain `javac c/*.java`. The tests are also in the default package, because Java cannot import default-package classes from a named package.

## 4. Test strategy and edge cases

`u/PizzaFactoryTests.java` has 21 JUnit 4 tests in four groups:

1. **Factory creation.** Each type name returns the correct concrete class.
2. **Factory edge cases:**
   - mixed-case input
   - `null` input
   - empty string
   - an unknown type (`"mystery"`)
   - untrimmed or alternate spellings (`" cheese "`, `"gluten-free"`, `"gluten free"`, and `"peperoni"`, the lab handout's spelling), which all return `null`
   - each call returns a *new* instance
3. **Store:** the store orders every type through its factory and returns `null` for unknown or `null` orders. Running `main()` prints exactly 16 lifecycle lines.
4. **Lifecycle and Liskov:**
   - `System.out` is captured, and each pizza (including the base `Pizza`) is checked to print exactly `Preparing/Baking/Cutting/Boxing <name>` in order.
   - One Liskov test runs the base type and all four subtypes through the same `makePizza(Pizza)` client and checks that each honors the base contract.

**Technology not covered in class:** The output-capture technique came from the AI assistant. `@Before` swaps `System.out` for a `PrintStream` wrapped around a `ByteArrayOutputStream`, so everything the pizzas print goes into an in-memory buffer. `@After` restores the real `System.out` so later tests and the console are unaffected. The test reads the buffer with `toString()` and splits it into lines with the regex `\R`, which matches any line terminator (`\n`, `\r\n`), so the tests pass on macOS, Linux, and Windows. This lets void methods like `bake()` be tested by what they print.

## 5. Conclusion

The solution meets every requirement: four pizza types with the four lifecycle methods, a factory that holds all object creation, a store that owns the factory, and a design where every pizza can be substituted for the base type. All 21 unit tests pass.

**Strengths:** The client is decoupled from the concrete classes, and new pizzas are easy to add.

**Weaknesses:**
- The factory returns `null` for bad input, so callers must check for it. `main` would throw a `NullPointerException` on an unknown order. Throwing `IllegalArgumentException` or returning an `Optional<Pizza>` would be safer.
- The `switch` must be edited for every new pizza, so it does not fully follow the Open/Closed Principle. A registry map or the Factory Method pattern (store subclasses) would fix that.
- `Pizza` could be `abstract` so an unspecified "plain" pizza cannot be built.
- `OrderPizza` does not follow Java's lowerCamelCase naming convention.

## AI usage

AI tools were used. The full prompt history, and the code or text each prompt produced, are in `agent_use.md`.
