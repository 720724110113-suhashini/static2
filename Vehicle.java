class Vehicle {
    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(String number, String type) {
        registrationNumber = number;
        vehicleType = type;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
    }

    static void displayCount() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equals(v2.vehicleType);
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");
        Vehicle v4 = new Vehicle("TN04GH3456", "Bus");

        System.out.println("Vehicle Details:");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        displayCount();

        System.out.println("\nCategory Comparison:");

        System.out.println("Vehicle 1 and Vehicle 2: "
                + compareCategory(v1, v2));

        System.out.println("Vehicle 1 and Vehicle 3: "
                + compareCategory(v1, v3));
    }
}