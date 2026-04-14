public class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand, String model, int year, String color, double fuelLevel) {
        super(brand, model, year, color, fuelLevel);
    }

    @Override
    public void accelerate() {
        System.out.println("Sedan is accelerating smoothly...");
    }

    public void accelerate(int speed) {
        System.out.println("Sedan is accelerating to " + speed + " km/h...");
    }

    public void accelerate(int speed, String mode) {
        System.out.println("Sedan is accelerating to " + speed + " km/h in " + mode + " mode...");
    }

    @Override
    public void stop() {
        System.out.println("Sedan is stopping gently...");
    }

    @Override
    public void gas() {
        System.out.println("Sedan is refueling...");
    }

    @Override
    public void openTrunk() {
        System.out.println("Sedan trunk is open.");
    }

    @Override
    public void playMusic() {
        System.out.println("Sedan is playing music.");
    }

    @Override
    public void useAirConditioner() {
        System.out.println("Sedan AC is on.");
    }
}
