public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", 2022, 4, "petrol");
        Vehicle motorcycle = new Motorcycle("Ural", 2019, true);
        Vehicle truck = new Truck("Volvo", 2021, 18.5, 3);

        Driver aidar = new Driver("Aidar", "KZ123456");
        Driver dana = new Driver("Dana", "KZ654321");

        car.setDriver(aidar);
        motorcycle.setDriver(dana);
        truck.setDriver(aidar); // same driver for two vehicles

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println();
        }

        System.out.println("--- Drivers ---");
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null) {
                vehicle.displayDriver();
            }
        }
    }
}
