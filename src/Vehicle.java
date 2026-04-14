public abstract class Vehicle {

    private String brand;
    private String model;
    private int year;
    private String color;
    private double fuelLevel;

    public Vehicle(String brand, String model, int year, String color, double fuelLevel) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.fuelLevel = fuelLevel;
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getColor() { return color; }
    public double getFuelLevel() { return fuelLevel; }
    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();
}