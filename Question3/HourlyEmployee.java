public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String name, int staffId, double hourlyRate, int hoursWorked) {
        super(name, staffId, 0); // Monthly salary is not applicable for hourly employees
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        } else {
            int overtimeHours = hoursWorked - 160;
            return (hourlyRate * 160) + (overtimeHours * hourlyRate * 1.5);
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
    public int getHoursWorked() {
        return hoursWorked;
    }

    
}
