public class Bus extends Vehicle {

    public Bus(String brand, String model, int year, String color, double fuelLevel) {
        super(brand, model, year, color, fuelLevel);
    }

    @Override
    public void accelerate() {
        System.out.println("Bus is accelerating slowly...");
    }

    @Override
    public void stop() {
        System.out.println("Bus is stopping to pick up passengers...");
    }

    @Override
    public void gas() {
        System.out.println("Bus is refueling at the depot...");
    }
}