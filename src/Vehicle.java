public abstract class Vehicle {
    private final String brand;
    private final int year;
    private final Engine engine;  // composition
    private Driver driver;        // aggregation, can be null

    protected Vehicle(String brand, int year) {
        this.brand = (brand != null) ? brand : "Unknown";
        this.year = year;
        this.engine = new Engine();
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year
                + ", engine running: " + engine.isRunning());
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void displayDriver() {
        if (driver == null) {
            System.out.println(brand + ": no driver assigned");
        } else {
            System.out.print(brand + " -> ");
            driver.displayDriverInfo();
        }
    }

    protected String getBrand() {
        return brand;
    }

    protected void setEngineRunning(boolean running) {
        engine.setRunning(running);
    }
}
