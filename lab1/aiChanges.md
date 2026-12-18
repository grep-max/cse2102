# AI Changes vs. Student Work

This file documents the changes made by the AI to correct the lab, compared with what the student originally had.

Prompts: "explain the rookie issues in this lab, and fix the misunderstandings the student had, while explaining them"

"create a .md called aiChanges where you can put the changes YOU made, vs. what the student already had. it can live outside of c and u" (which generated this document)

## 1) CarRunner.java

### Student version issue
- The class was not structured correctly.
- Methods were placed outside the class body after the closing brace.
- `@Override` was used in the wrong place.
- The hybrid MPG method was written as if it were a field, not a method call.
- There was no proper `main` method to run the program.

### AI-corrected version
- Rebuilt the class as a valid Java class.
- Moved the method inside the class body.
- Implemented `calcMPGboth()` correctly as a real method returning an average.
- Added a working `main` method to demonstrate the car calculations.

### Corrected code pattern
```java
public class CarRunner extends HybridVehicle implements HybridInterface {
    @Override
    public double calcMPGboth() {
        return (calcGasMPG() + calcMPGe()) / 2.0;
    }

    public static void main(String[] args) {
        CarRunner car = new CarRunner();
        car.setMilesfromGas(300);
        car.setGallonsfromGas(10);
        car.setElectricMiles(120);
        car.setkWh(30);

        System.out.println("Gas MPG: " + car.calcGasMPG());
        System.out.println("Electric MPGe: " + car.calcMPGe());
        System.out.println("Combined MPG: " + car.calcMPGboth());
    }
}
```

---

## 2) HybridVehicle.java

### Student version issue
- Methods were placed after the class ended.
- The code used `HybridVehicle.miles` and `HybridVehicle.gallons` instead of instance fields.
- It incorrectly referenced `Emiles` and `total_kWh` without matching the actual field names.
- `setElectricMiles` used a semicolon after the method, which is not valid in this context.
- `calcGasMPG()` and `calcMPGe()` were not implemented correctly as instance behavior.

### AI-corrected version
- Restored proper class structure.
- Converted fields to instance fields with `this` references.
- Corrected method implementations to use matching variable names.
- Added `@Override` correctly and kept the interface methods valid.
- Fixed the electric formula to use `electricMiles` and `total_kWh` properly.

### Corrected code pattern
```java
public class HybridVehicle implements GasolineInterface, ElectricInterface {
    private double miles = 0;
    private double electricMiles = 0;
    private double gallons = 0;
    private double total_kWh = 0;

    @Override
    public void setMilesfromGas(double miles) {
        this.miles = miles;
    }

    @Override
    public void setGallonsfromGas(double gallons) {
        this.gallons = gallons;
    }

    @Override
    public double calcGasMPG() {
        return miles / gallons;
    }

    @Override
    public double calcMPGe() {
        return 33.7 * electricMiles / total_kWh;
    }

    @Override
    public void setElectricMiles(double electricMiles) {
        this.electricMiles = electricMiles;
    }

    @Override
    public void setkWh(double total_kWh) {
        this.total_kWh = total_kWh;
    }
}
```

---

## 3) Core Java misunderstandings fixed

### Misunderstanding: class vs. object state
Student approach:
- Used `HybridVehicle.field` instead of instance variables.

AI fix:
- Used `this.field` inside instance methods.

### Misunderstanding: method calls vs. variables
Student approach:
- Wrote method names as if they were data fields.

AI fix:
- Called methods with parentheses: `calcGasMPG()`, `calcMPGe()`.

### Misunderstanding: Java syntax rules
Student approach:
- Put code after a closing brace.
- Left `@Override` in the wrong context.
- Added invalid method terminators.

AI fix:
- Restored valid class syntax and method placement.

### Misunderstanding: object behavior
Student approach:
- Did not understand that the class should manipulate its own instance fields.

AI fix:
- Implemented realistic object behavior that stores and calculates values correctly.

---

## 4) Verified result
After the corrections, the project compiled and ran successfully:

```text
Gas MPG: 30.0
Electric MPGe: 134.8
Combined MPG: 82.4
```

This confirms the corrected version works as intended.

# AI created LAB_REPORT/README
"create a readme and lab report. Include this prompt in the creation of both .md files: The README.md file describes how to build, test, and run your system.
The LAB_REPORT.md file has the following sections (in at most 2 pages)
1. Describe the lab objective (see the top of this file)
2. The design and architecture of your solution

3. Any notable implementation details for your solution
4. Your test strategy and mention edge cases
5. Your conclusion including a brief analysis of your solution"

All of these prompts were run featuring a mix of Claude Sonnet 5, GPT 5.6 Sol, GPT 5.6 Terra, in Agent mode