# Lab 2 – Pizza Factory

A Java implementation of the Factory pattern: a `PizzaStore` owns a `PizzaFactory`, which builds Cheese, Greek, Pepperoni, and GlutenFree pizzas. Every pizza goes through `prepare()`, `bake()`, `cut()`, `box()`.

## Layout

```
Lab2/
├── c/            source code (default package)
│   ├── Pizza.java            base type with the four lifecycle methods
│   ├── CheesePizza.java      \
│   ├── GreekPizza.java        |  concrete pizzas (subtypes of Pizza)
│   ├── PepperoniPizza.java    |
│   ├── GlutenFreePizza.java  /
│   ├── PizzaFactory.java     creates a Pizza from a type name
│   └── PizzaStore.java       has a PizzaFactory; contains main()
├── u/            JUnit 4 unit tests
│   └── PizzaFactoryTests.java
├── lib/          junit-4.13.2.jar, hamcrest-core-1.3.jar
├── README.md
├── LAB_REPORT.md
└── agent_use.md  AI prompt log
```

## Requirements

- JDK 8 or newer (tested with OpenJDK 17)
- The JUnit 4 jars in `lib/` (included)

Run every command from the `Lab2` directory. On Windows, use `;` instead of `:` in classpaths.

## Build

```bash
mkdir -p bin && javac -d bin c/*.java
```

## Run

```bash
java -cp bin PizzaStore
```

The store orders a Cheese, Greek, GlutenFree, and Pepperoni pizza and prints each lifecycle step.

## Test

Compile the tests against the compiled source, then run them with the JUnit 4 console runner:

```bash
javac -d bin -cp bin:lib/junit-4.13.2.jar u/*.java
```

```bash
java -cp bin:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar org.junit.runner.JUnitCore PizzaFactoryTests
```

Expected output ends with `OK (21 tests)`.

## Clean

```bash
rm -rf bin
```
