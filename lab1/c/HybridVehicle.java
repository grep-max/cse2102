public class HybridVehicle implements GasolineInterface, ElectricInterface {
    private double miles = 0;
    private double electricMiles = 0;
    private double gallons = 0;
    private double total_kWh = 0;

    private static void validateNonNegative(String fieldName, double value) {
        if (value < 0) {
            throw new IllegalArgumentException(fieldName + " cannot be negative.");
        }
    }

    @Override
    public void setMilesfromGas(double miles) {
        validateNonNegative("miles", miles);
        this.miles = miles;
    }

    @Override
    public void setGallonsfromGas(double gallons) {
        validateNonNegative("gallons", gallons);
        this.gallons = gallons;
    }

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

    @Override
    public void setElectricMiles(double electricMiles) {
        validateNonNegative("electricMiles", electricMiles);
        this.electricMiles = electricMiles;
    }

    @Override
    public void setkWh(double total_kWh) {
        validateNonNegative("total_kWh", total_kWh);
        this.total_kWh = total_kWh;
    }
}

