public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    public static final double RATE_PER_KM = 1.5;

    public Vehicle(String registrationNumber, int capacity,double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }
    public double getBaseFare() {
        return baseFare;
    }
    public double calculateFare(double distance) {
        return baseFare + (distance * RATE_PER_KM);
    }
    public String getDetails() {
        return "Reg: " + registrationNumber + "| Capacity: " + capacity;
    }
}
