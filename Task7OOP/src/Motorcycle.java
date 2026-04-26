class Motorcycle extends Vehicle implements Moveable, EnginePowered {
    public Motorcycle(String brand, String model, int maxSpeed, int capacity, double fuelLevel) {
        super(brand, model, maxSpeed, capacity);
        this.fuelLevel = fuelLevel;
    }
    double fuelLevel;
    boolean isEngineStarted = false;

    @Override
    public void startEngine() {
        isEngineStarted = true;
        System.out.println("brbrbbr");
    }

    @Override
    public void refuel() {
        fuelLevel = 100;
        System.out.println("fuel");
    }

    @Override
    public void start() {
        if (isEngineStarted) {
            System.out.println("ryhae");
        } else {
            System.out.println("ne");
        }
    }

    @Override
    public void calculateRange() {
        double range = fuelLevel * 1.5;
        System.out.println("Запас ходу: " + range + " км");
    }

    @Override
    public void stop() {
        System.out.println("stop.");
    }

}