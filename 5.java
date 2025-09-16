class Vehicle {
    private String vehicleId, brand, model;
    private double rentPerDay;
    private boolean isAvailable;
    private static int totalVehicles = 0;
    private static double totalRevenue = 0;
    private static String companyName;
    private static int rentalDays = 0;
    private static int counter = 1;

    public Vehicle(String brand, String model, double rent) {
        this.vehicleId = "V" + String.format("%03d", counter++);
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rent;
        this.isAvailable = true;
        totalVehicles++;
    }

    public void rentVehicle(int days) {
        if (isAvailable) {
            double rent = calculateRent(days);
            isAvailable = false;
            rentalDays += days;
            totalRevenue += rent;
        }
    }

    public void returnVehicle() { isAvailable = true; }

    private double calculateRent(int days) { return rentPerDay * days; }

    public static void setCompanyName(String name) { companyName = name; }
    public static double getTotalRevenue() { return totalRevenue; }
    public static double getAverageRentPerDay() { return rentalDays == 0 ? 0 : totalRevenue / rentalDays; }

    public void displayVehicleInfo() {
        System.out.println(vehicleId + " " + brand + " " + model + " Rent/Day:" + rentPerDay + " Available:" + isAvailable);
    }

    public static void displayCompanyStats() {
        System.out.println("Company:" + companyName + " TotalVehicles:" + totalVehicles + " Revenue:" + totalRevenue);
    }

    public static void main(String[] args) {
        Vehicle.setCompanyName("ZoomCars");
        Vehicle v1 = new Vehicle("Toyota", "Corolla", 50);
        Vehicle v2 = new Vehicle("Honda", "Civic", 60);
        v1.rentVehicle(5);
        v2.rentVehicle(3);
        v1.displayVehicleInfo();
        v2.displayVehicleInfo();
        Vehicle.displayCompanyStats();
    }
}