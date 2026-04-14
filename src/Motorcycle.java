public class Motorcycle extends Vehicle {

    public Motorcycle(String brand, String model, int year, String color, double fuelLevel) {
        super(brand, model, year, color, fuelLevel);
    }

    @Override
    public void accelerate() {
        System.out.println("Motorcycle is accelerating at high speed!");
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle is stopping...");
    }

    @Override
    public void gas() {
        System.out.println("Motorcycle is being refueled...");
    }
}