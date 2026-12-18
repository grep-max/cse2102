# Lab Report

## 1. Lab objective

The objective of this lab was to implement and validate a hybrid vehicle system using Java interfaces and a concrete class. The solution needed to model both gasoline and electric vehicle calculations, combine them in a hybrid context, and apply defensive validation to handle invalid numeric inputs. The assignment also emphasized understanding inheritance, interface implementation, and object state management.

## 2. Design and architecture of the solution

The solution is organized around a small object-oriented design:

- `GasolineInterface` defines gasoline-related behavior, including setting miles and gallons and calculating MPG.
- `ElectricInterface` defines electric-related behavior, including setting electric miles and total kWh and calculating MPGe.
- `HybridInterface` defines the combined hybrid calculation.
- `HybridVehicle` implements both fuel-related interfaces and stores the relevant instance data.
- `CarRunner` extends `HybridVehicle` and provides the runnable demo entry point for the lab.

This design keeps the logic separated by responsibility:
- fuel data and gas calculations live in the gasoline interface implementation
- electric data and electric calculations live in the electric interface implementation
- the hybrid class combines both domains for the overall hybrid output

## 3. Notable implementation details

Several implementation details were important for correctness:

- Instance fields were used instead of class-level references so each object stores its own vehicle state.
- Method calls were implemented with parentheses, such as `calcGasMPG()` and `calcMPGe()`, instead of treating methods as field values.
- Validation was added to reject negative input values for mileage, gallons, electric mileage, and kWh.
- Zero values were allowed when setting the totals, but calculations that divide by zero were explicitly blocked to avoid invalid results.
- `CarRunner` includes a `main` method so the program can be executed as a Java application.

This structure made the implementation easier to reason about and also improved reliability by preventing invalid state from being stored.

## 4. Test strategy and edge cases

The project includes unit tests in the `u` folder to validate the main behaviors and edge cases. The testing strategy focused on both normal functionality and defensive input handling.

Test coverage includes:
- default state initialization
- setting and storing miles, gallons, electric miles, and kWh
- valid MPG and MPGe calculations
- combined hybrid MPG calculation
- negative input rejection
- zero-value handling for setters
- zero-value rejection in division-based calculations
- object creation for the runner class

Examples of edge cases covered:
- negative gallons
- negative kWh
- zero gallons used for MPG calculation
- zero kWh used for MPGe calculation
- missing or invalid input scenarios in the broader validation mindset

The test suite demonstrates that the class behaves correctly for both typical and failure cases.

## 5. Conclusion

This lab successfully demonstrates the core Java concepts required for the assignment: interface design, inheritance, instance state, method implementation, and validation logic. The final solution is simple but strong because it separates responsibilities clearly and ensures invalid data does not produce incorrect calculations.

The solution is effective for the scope of the lab because it balances correctness and readability. The validation logic prevents common beginner mistakes, and the test suite verifies both standard behavior and edge cases. Overall, the project is a solid implementation of the hybrid vehicle concept and a good demonstration of object-oriented design in Java.
