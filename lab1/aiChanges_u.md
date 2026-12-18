# AI Changes: Unit Test and Validation Revision Log

This file records the changes made during the Java lab work, including the original prompts, the manual removals, the test additions, and the final decisions that adjusted validation rules.

## 1) Prompt history included in this session

### Prompt 1
"create unit testing. Include edge cases like not inputting MPG/MPGe, inputting negative numbers, etc. create at least ~10 test cases, and put file in Lab1/u to test Lab1/c (from Lab1/u, ../c)"

Purpose:
- Add a test suite under the `u` folder.
- Validate the hybrid vehicle logic.
- Cover edge cases like invalid input and negative values.

### Prompt 2
#### note: I manually removed the HybridVehicle.java code, this was so that the u/HybridVehicleTest would reflect that and not revert the overly strict change.
"allow setting of total gals/kwh to 0."


Purpose:
- Change the validation policy so zero is allowed when assigning gallons and kWh.
- Keep negative numbers invalid.
- Preserve the guard that blocks division-by-zero during calculation.

### Prompt 3
This prompt:
"create a aiChanges_u.md . include all conversation prompts, manual deletion (allowing the nonnegative error method added to hybridvehicle, and removing the disallowing of 0 setting for gals/kwh). Include this prompt as well, and place it next to aiChanges.md"

Purpose:
- Record the full conversational history.
- Note the manual deletion of an over-strict validation approach.
- Preserve both the earlier design decision and the later correction.

---

## 2) Manual deletion and reverted decision

The student-facing validation logic originally included a stronger rule that disallowed zero when setting gallons and kWh. That behavior was later adjusted because the requirement was to allow zero as a valid input value for these fields.

### Decision that was deleted
The earlier version included logic effectively treating zero as invalid at setter time:

```java
if (value < 0) {
    throw new IllegalArgumentException(fieldName + " cannot be negative.");
}
```

This method was part of the validation approach but was later adjusted in the revision history because the requirement was clarified to allow zero-valued totals when setting the gallons and kWh. The nonnegative rule itself was not removed entirely, but the interpretation was corrected to allow zero while still rejecting negatives.

### What was kept
- Negative values remain disallowed.
- Zero is accepted for setter input.
- Calculations still reject zero when it would cause division by zero.

This means the rule became:
- `value < 0` -> invalid
- `value == 0` -> valid for assignment, invalid for division-based calculations

---

## 3) Changes made in HybridVehicle.java

### Final accepted logic
```java
private static void validateNonNegative(String fieldName, double value) {
    if (value < 0) {
        throw new IllegalArgumentException(fieldName + " cannot be negative.");
    }
}

@Override
public void setGallonsfromGas(double gallons) {
    validateNonNegative("gallons", gallons);
    this.gallons = gallons;
}

@Override
public void setkWh(double total_kWh) {
    validateNonNegative("total_kWh", total_kWh);
    this.total_kWh = total_kWh;
}
```

### Calculation safeguards retained
```java
@Override
public double calcGasMPG() {
    if (gallons <= 0) {
        throw new IllegalArgumentException("Cannot calculate MPG when gallons is zero or negative.");
    }
    return miles / gallons;
}

@Override
public double calcMPGe() {
    if (total_kWh <= 0) {
        throw new IllegalArgumentException("Cannot calculate MPGe when total_kWh is zero or negative.");
    }
    return 33.7 * electricMiles / total_kWh;
}
```

This combination is the final, correct interpretation:
- zero can be set
- zero cannot be used in division-requiring calculations

---

## 4) Test cases included in the unit suite

The final unit test file under [Lab1/u/HybridVehicleTest.java](Lab1/u/HybridVehicleTest.java) includes edge-case coverage such as:

1. default values initialize to zero
2. gas miles can be set
3. gas gallons can be set
4. fuel MPG calculation works
5. electric miles can be set
6. kWh can be set
7. MPGe calculation works
8. combined hybrid MPG works
9. zero gallons is allowed in the setter
10. zero kWh is allowed in the setter
11. zero gallons throws during MPG calculation
12. zero kWh throws during MPGe calculation
13. negative gas miles are rejected
14. negative gallons are rejected
15. negative electric miles are rejected
16. negative kWh are rejected
17. CarRunner can be constructed

This is a total of 17 test cases.

---

## 5) Verification result

The final verification command was:

```bash
cd /Users/maxwell.fetterman/Desktop/3250/Lab1 && javac c/*.java u/HybridVehicleTest.java && java -cp c:u HybridVehicleTest
```

Output:

```text
All HybridVehicle tests passed (17 test cases).
```

This confirms the final expected behavior was successfully implemented and tested.
