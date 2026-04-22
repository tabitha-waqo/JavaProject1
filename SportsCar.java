class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void accelerate() {
        System.out.println("SportsCar accelerating VERY fast!");
    }

    @Override
    void stop() {
        System.out.println("SportsCar stopping quickly.");
    }

    @Override
    void gas() {
        System.out.println("SportsCar refueling premium fuel.");
    }

    @Override
    public void openTrunk() {
        System.out.println("SportsCar trunk opened.");
    }

    @Override
    public void playRadio() {
        System.out.println("SportsCar playing loud music.");
    }
}