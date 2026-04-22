public class Main {
    public static void main(String[] args) {

        // Create Sedan object
        Sedan sedan = new Sedan("Toyota", 60);

        // OVERRIDING
        sedan.accelerate();

        // OVERLOADING
        sedan.accelerate(20);

        sedan.stop();
        sedan.gas();
        sedan.openTrunk();
        sedan.playRadio();

        System.out.println("------------------");

        // Test other classes
        Motorcycle bike = new Motorcycle("Yamaha", 80);
        bike.accelerate();

        Bus bus = new Bus("Volvo", 50);
        bus.accelerate();
    }
}