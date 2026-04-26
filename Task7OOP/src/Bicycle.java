class Bicycle extends Vehicle implements Moveable{
public Bicycle(String brand, String model, int maxSpeed, int capacity) {
    super(brand, model, maxSpeed, capacity);
}

    @Override
    public void start() {
        System.out.println("kryte");
    }

    @Override
    public void stop() {
        System.out.println("stop");
    }
}
