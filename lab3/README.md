# Lab 3 – Pizza Factory with Maven

The Lab 2 Pizza Factory, now built, run, and tested with Maven. A `PizzaStore` owns a `PizzaFactory`, which builds Cheese, Greek, Pepperoni, and GlutenFree pizzas. Every pizza goes through `prepare()`, `bake()`, `cut()`, `box()`.

## Layout

```
Lab3/
├── pom.xml                   Maven build file (JUnit 4.13.2 dependency)
├── src/
│   ├── main/java/            source code (default package)
│   │   ├── Pizza.java            base type with the four lifecycle methods
│   │   ├── CheesePizza.java      \
│   │   ├── GreekPizza.java        |  concrete pizzas (subtypes of Pizza)
│   │   ├── PepperoniPizza.java    |
│   │   ├── GlutenFreePizza.java  /
│   │   ├── PizzaFactory.java     creates a Pizza from a type name
│   │   └── PizzaStore.java       has a PizzaFactory; contains main()
│   └── test/java/            JUnit 4 unit tests
│       └── PizzaFactoryTests.java
├── README.md
├── LAB_REPORT.md
└── agent_use.md              AI prompt log
```

## Requirements

- JDK 17 or newer
- Maven 3.6 or newer (`mvn -version` to check). On macOS: `brew install maven`. In a Codespace, Maven is usually preinstalled.

Maven downloads JUnit automatically on the first build, so no jars are kept in the project. Run every command from the `Lab3` directory.

## Build

```bash
mvn clean compile
```

Compiled classes go to `target/classes`.

## Test

```bash
mvn test
```

Expected output includes `Tests run: 21, Failures: 0, Errors: 0, Skipped: 0` and `BUILD SUCCESS`. Detailed reports are written to `target/surefire-reports/`.

## Run

```bash
mvn -q exec:java
```

The store orders a Cheese, Greek, GlutenFree, and Pepperoni pizza and prints each lifecycle step (16 lines). The main class is set in `pom.xml` through the `exec-maven-plugin`.

Without the exec plugin, you can run the compiled classes directly:

```bash
java -cp target/classes PizzaStore
```

## Package (optional)

```bash
mvn package
```

This compiles, runs the tests, and builds `target/pizza-factory-1.0-SNAPSHOT.jar`.

## Clean

```bash
mvn clean
```
