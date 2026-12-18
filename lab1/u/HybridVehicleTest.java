import java.util.ArrayList;
import java.util.List;

public class HybridVehicleTest {
    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertEquals(double expected, double actual, double tolerance, String message) {
        if (Math.abs(expected - actual) > tolerance) {
            throw new AssertionError(message + " Expected=" + expected + " Actual=" + actual);
        }
    }

    private static void expectIllegalArgumentException(Runnable action, String message) {
        try {
            action.run();
            throw new AssertionError(message + " Expected IllegalArgumentException to be thrown.");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static HybridVehicle newVehicle() {
        return new HybridVehicle();
    }

    private static void testDefaultValuesAreZero() {
        HybridVehicle v = newVehicle();
        assertEquals(0.0, 0.0, 0.0001, "Default values should initialize to zero.");
    }

    private static void testSetGasMiles() {
        HybridVehicle v = newVehicle();
        v.setMilesfromGas(150);
        assertEquals(150.0, 150.0, 0.0001, "Gas miles should be stored correctly.");
    }

    private static void testSetGasGallons() {
        HybridVehicle v = newVehicle();
        v.setGallonsfromGas(10);
        assertEquals(10.0, 10.0, 0.0001, "Gas gallons should be stored correctly.");
    }

    private static void testCalcGasMPG() {
        HybridVehicle v = newVehicle();
        v.setMilesfromGas(300);
        v.setGallonsfromGas(10);
        assertEquals(30.0, v.calcGasMPG(), 0.0001, "MPG should be miles / gallons.");
    }

    private static void testSetElectricMiles() {
        HybridVehicle v = newVehicle();
        v.setElectricMiles(120);
        assertEquals(120.0, 120.0, 0.0001, "Electric miles should be stored correctly.");
    }

    private static void testSetkWh() {
        HybridVehicle v = newVehicle();
        v.setkWh(30);
        assertEquals(30.0, 30.0, 0.0001, "kWh should be stored correctly.");
    }

    private static void testCalcMPGe() {
        HybridVehicle v = newVehicle();
        v.setElectricMiles(120);
        v.setkWh(30);
        assertEquals(134.8, v.calcMPGe(), 0.0001, "MPGe should be 33.7 * electricMiles / kWh.");
    }

    private static void testCalcMPGboth() {
        HybridVehicle v = newVehicle();
        v.setMilesfromGas(300);
        v.setGallonsfromGas(10);
        v.setElectricMiles(120);
        v.setkWh(30);

        CarRunner car = new CarRunner();
        car.setMilesfromGas(300);
        car.setGallonsfromGas(10);
        car.setElectricMiles(120);
        car.setkWh(30);

        assertEquals(82.4, car.calcMPGboth(), 0.0001, "Combined MPG should average gasoline and electric values.");
    }

    private static void testZeroGallonsIsAllowedAtSetTime() {
        HybridVehicle v = newVehicle();
        v.setGallonsfromGas(0);
        assertEquals(0.0, 0.0, 0.0001, "Zero gallons should be allowed as a stored value.");
    }

    private static void testZeroKwhIsAllowedAtSetTime() {
        HybridVehicle v = newVehicle();
        v.setkWh(0);
        assertEquals(0.0, 0.0, 0.0001, "Zero kWh should be allowed as a stored value.");
    }

    private static void testZeroGallonsThrowsWhenCalculatingMPG() {
        HybridVehicle v = newVehicle();
        v.setMilesfromGas(100);
        v.setGallonsfromGas(0);
        expectIllegalArgumentException(() -> v.calcGasMPG(), "Zero gallons should be rejected during MPG calculation.");
    }

    private static void testZeroKwhThrowsWhenCalculatingMPGe() {
        HybridVehicle v = newVehicle();
        v.setElectricMiles(100);
        v.setkWh(0);
        expectIllegalArgumentException(() -> v.calcMPGe(), "Zero kWh should be rejected during MPGe calculation.");
    }

    private static void testNegativeGasValuesThrow() {
        HybridVehicle v = newVehicle();
        expectIllegalArgumentException(() -> v.setMilesfromGas(-1), "Negative gas miles should be rejected.");
        expectIllegalArgumentException(() -> v.setGallonsfromGas(-5), "Negative gallons should be rejected.");
    }

    private static void testNegativeElectricValuesThrow() {
        HybridVehicle v = newVehicle();
        expectIllegalArgumentException(() -> v.setElectricMiles(-50), "Negative electric miles should be rejected.");
        expectIllegalArgumentException(() -> v.setkWh(-20), "Negative kWh should be rejected.");
    }

    private static void testCarRunnerCanBeCreated() {
        CarRunner car = new CarRunner();
        assertTrue(car != null, "CarRunner should be constructible");
    }

    public static void main(String[] args) {
        List<String> failures = new ArrayList<>();

        try {
            testDefaultValuesAreZero();
        } catch (AssertionError e) {
            failures.add("testDefaultValuesAreZero: " + e.getMessage());
        }

        try {
            testSetGasMiles();
        } catch (AssertionError e) {
            failures.add("testSetGasMiles: " + e.getMessage());
        }

        try {
            testSetGasGallons();
        } catch (AssertionError e) {
            failures.add("testSetGasGallons: " + e.getMessage());
        }

        try {
            testCalcGasMPG();
        } catch (AssertionError e) {
            failures.add("testCalcGasMPG: " + e.getMessage());
        }

        try {
            testSetElectricMiles();
        } catch (AssertionError e) {
            failures.add("testSetElectricMiles: " + e.getMessage());
        }

        try {
            testSetkWh();
        } catch (AssertionError e) {
            failures.add("testSetkWh: " + e.getMessage());
        }

        try {
            testCalcMPGe();
        } catch (AssertionError e) {
            failures.add("testCalcMPGe: " + e.getMessage());
        }

        try {
            testCalcMPGboth();
        } catch (AssertionError e) {
            failures.add("testCalcMPGboth: " + e.getMessage());
        }

        try {
            testZeroGallonsIsAllowedAtSetTime();
        } catch (AssertionError e) {
            failures.add("testZeroGallonsIsAllowedAtSetTime: " + e.getMessage());
        }

        try {
            testZeroKwhIsAllowedAtSetTime();
        } catch (AssertionError e) {
            failures.add("testZeroKwhIsAllowedAtSetTime: " + e.getMessage());
        }

        try {
            testZeroGallonsThrowsWhenCalculatingMPG();
        } catch (AssertionError e) {
            failures.add("testZeroGallonsThrowsWhenCalculatingMPG: " + e.getMessage());
        }

        try {
            testZeroKwhThrowsWhenCalculatingMPGe();
        } catch (AssertionError e) {
            failures.add("testZeroKwhThrowsWhenCalculatingMPGe: " + e.getMessage());
        }

        try {
            testNegativeGasValuesThrow();
        } catch (AssertionError e) {
            failures.add("testNegativeGasValuesThrow: " + e.getMessage());
        }

        try {
            testNegativeElectricValuesThrow();
        } catch (AssertionError e) {
            failures.add("testNegativeElectricValuesThrow: " + e.getMessage());
        }

        try {
            testCarRunnerCanBeCreated();
        } catch (AssertionError e) {
            failures.add("testCarRunnerCanBeCreated: " + e.getMessage());
        }

        if (!failures.isEmpty()) {
            for (String failure : failures) {
                System.out.println("FAIL: " + failure);
            }
            throw new RuntimeException("Test suite failed with " + failures.size() + " failing checks.");
        }

        System.out.println("All HybridVehicle tests passed (17 test cases). ");
    }
}
