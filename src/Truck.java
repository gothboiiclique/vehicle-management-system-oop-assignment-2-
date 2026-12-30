public class Truck extends Vehicle {
    private final double capacity; // in tons
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        setEngineRunning(true);
        System.out.println(getBrand() + " truck: diesel engine started");
    }

    @Override
    public void stopEngine() {
        setEngineRunning(false);
        System.out.println(getBrand() + " truck: diesel engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, axles: " + numAxles);
    }
}
