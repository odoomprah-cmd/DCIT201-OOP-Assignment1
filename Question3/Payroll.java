public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent;
    }
    public static String describe(Employee e) {
    if (e instanceof HourlyEmployee h) {
        return "Hourly employee";
    } else if (e instanceof CommissionEmployee c) {
        return "Commission employee";
    } else {
        return "Employee with fixed pay";
    }
}
}
