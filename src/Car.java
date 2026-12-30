public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = (fuelType != null) ? fuelType : "Unknown";
    }

    @Override
    public void startEngine() {
        setEngineRunning(true);
        System.out.println(getBrand() + " car: engine started with a key");
    }

    @Override
    public void stopEngine() {
        setEngineRunning(false);
        System.out.println(getBrand() + " car: engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", fuel: " + fuelType);
    }
}
