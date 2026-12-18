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
