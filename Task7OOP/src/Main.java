public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Car("Bu", "M5", 250, 5, 40.0);
        vehicles[1] = new Motorcycle("Yamaha", "R1", 299, 2, 15.0);
        vehicles[2] = new Bicycle("Giant", "Talons", 40, 1);

        for (Vehicle v : vehicles) {
            testVehicle(v);
            System.out.println("--------------------");
        }
    }

    public static void testVehicle(Vehicle v) {
        v.displayInfo();

        if (v instanceof EnginePowered) {
            EnginePowered engineVehicle = (EnginePowered) v;
            engineVehicle.refuel();
            engineVehicle.startEngine();
            engineVehicle.calculateRange();
        }

        if (v instanceof Moveable) {
            ((Moveable) v).start();
            ((Moveable) v).stop();
        }
    }
}