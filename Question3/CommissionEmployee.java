public class CommissionEmployee extends Employee {
    private double sales;
    private double commissionRate;

    public CommissionEmployee(String name, int staffId, double sales, double baseSalary, double commissionRate) {
        super(name, staffId, baseSalary);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (sales * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
    public double getSales() {
        return sales;
    }
}
