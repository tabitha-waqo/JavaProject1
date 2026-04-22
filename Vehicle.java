abstract class Vehicle {
    String brand;
    int speed;

    // Constructor
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Abstract methods (no body)
    abstract void accelerate();
    abstract void stop();
    abstract void gas();
}