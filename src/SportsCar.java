public class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand, String model, int year, String color, double fuelLevel) {
        super(brand, model, year, color, fuelLevel);
    }

    @Override
    public void accelerate() {
        System.out.println("Sports Car is accelerating FAST!");
    }

    @Override
    public void stop() {
        System.out.println("Sports Car is braking hard!");
    }

    @Override
    public void gas() {
        System.out.println("Sports Car is refueling with premium fuel...");
    }

    @Override
    public void openTrunk() {
        System.out.println("Sports Car boot is open.");
    }

    @Override
    public void playMusic() {
        System.out.println("Sports Car is playing music loudly!");
    }

    @Override
    public void useAirConditioner() {
        System.out.println("Sports Car AC is on.");
    }
}