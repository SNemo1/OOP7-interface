public abstract class Vehicle {
    private String modal;
    private String brand;
    private int maxSpeed;
    private double capacity;

    public Vehicle(String modal,String brand,int maxSpeed,double capacit){
        this.brand = brand;
        this.modal = modal;
        this.maxSpeed = maxSpeed;
        this.capacity = capacit;
    }
    public void displayInfo() {
        System.out.println(brand + " " + modal + " | Швидкість: " + maxSpeed);
    }

    public void showCapacity() {
        System.out.println("Місткість: " + capacity);
    }
}

