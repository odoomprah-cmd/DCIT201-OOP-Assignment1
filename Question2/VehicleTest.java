public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("XYZ-4526-21", 30, 5.0, "Accra to Kasoa");
        vehicles[1] = new Taxi("GHA-1234-31", 10.0, true);
        vehicles[2] = new IntercityBus("DE-7897-44", 40, 20.0, "STC");
        vehicles[3] = new VipBus("GR-9988-24", 45, 30.0, "RoyalVVIP", true);
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20 km: " + vehicle.calculateFare(20));
        }

        

    }
}
