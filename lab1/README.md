# Hybrid Vehicle Lab

This project implements a simple hybrid vehicle model in Java using interfaces and a concrete `HybridVehicle` class. It demonstrates:
- gasoline-only vehicle behavior
- electric-only vehicle behavior
- combined hybrid calculations
- validation for invalid numeric inputs

## Project structure

- `c/` — Java source files for the lab implementation
- `u/` — unit tests for validation and behavior

## Build

From the project root (`Lab1`):

```bash
javac c/*.java
```

If you want to compile the test file as well:

```bash
javac c/*.java u/HybridVehicleTest.java
```

## Run the program

From the project root:

```bash
java -cp c CarRunner
```

This runs the sample `CarRunner` program and prints the gas MPG, electric MPGe, and combined MPG values.

## Run the unit tests

From the project root:

```bash
java -cp c:u HybridVehicleTest
```

If the test file has not been compiled yet, compile it first:

```bash
javac c/*.java u/HybridVehicleTest.java
java -cp c:u HybridVehicleTest
```

## Edge-case behavior

The implementation includes validation for:
- negative numbers in mileage, gallons, electric mileage, and kWh
- zero gallons or zero kWh during division-based calculations
- invalid calculation attempts that would otherwise divide by zero

## Notes

The project is intentionally simple and focuses on understanding:
- interface implementation
- inheritance
- instance variables and method calls
- defensive validation
- basic unit testing in Java
