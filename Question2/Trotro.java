public class Trotro extends Vehicle {
    private  String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    public String getRoute() {
        return route;
    }
    @Override
    public double calculateFare(double distance) {
        return baseFare + (0.80 * distance);
    }
    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
