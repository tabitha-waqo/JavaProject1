class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand, int speed) {
        super(brand, speed);
    }

    // OVERRIDING
    @Override
    void accelerate() {
        System.out.println("Sedan accelerating smoothly.");
    }

    // OVERLOADING (same method name, different parameters)
    void accelerate(int increase) {
        speed += increase;
        System.out.println("Sedan speed increased to " + speed);
    }

    @Override
    void stop() {
        System.out.println("Sedan stopping.");
    }

    @Override
    void gas() {
        System.out.println("Sedan refueling.");
    }

    @Override
    public void openTrunk() {
        System.out.println("Sedan trunk opened.");
    }

    @Override
    public void playRadio() {
        System.out.println("Sedan playing music.");
    }
}