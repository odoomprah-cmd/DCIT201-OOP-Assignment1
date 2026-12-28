public class Taxi extends Vehicle {
    private boolean airConditioning;

    public Taxi(String reg, double baseFare, boolean airConditioning) {
        super(reg, 4, baseFare);
        this.airConditioning = airConditioning;
    }
    public boolean isAirConditioning() {
        return airConditioning;
    }
    @Override
    public double calculateFare(double distance) {
        double fare = super.calculateFare(distance);
        if (airConditioning) {
            fare += (fare * 0.2); // Add 20% for air conditioning
        }
        return fare;
    }
    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C " + (airConditioning ? "Yes" : "No");
    }
    
}
