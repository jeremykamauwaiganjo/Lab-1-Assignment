public class Main {
    public static void main(String[] args) {

        Sedan sedan = new Sedan("Toyota", "Camry", 2022, "Black", 100.0);

        System.out.println("=== METHOD OVERRIDING ===");
        Vehicle v = new Sedan("Honda", "Accord", 2021, "White", 80.0);
        v.accelerate();

        System.out.println("\n=== METHOD OVERLOADING ===");
        sedan.accelerate();
        sedan.accelerate(120);
        sedan.accelerate(150, "Sport");

        System.out.println("\n=== AUTOMOBILE INTERFACE METHODS ===");
        sedan.openTrunk();
        sedan.playMusic();
        sedan.useAirConditioner();

        System.out.println("\n=== OTHER VEHICLE INFO ===");
        sedan.stop();
        sedan.gas();
        System.out.println("Brand: " + sedan.getBrand());
        System.out.println("Model: " + sedan.getModel());
        System.out.println("Year: " + sedan.getYear());
    }
}