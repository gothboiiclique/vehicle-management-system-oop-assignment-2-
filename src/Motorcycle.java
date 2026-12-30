public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        setEngineRunning(true);
        System.out.println(getBrand() + " motorcycle: engine started with a button");
    }

    @Override
    public void stopEngine() {
        setEngineRunning(false);
        System.out.println(getBrand() + " motorcycle: engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}
