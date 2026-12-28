public class PayrollTest {
    public static void main(String[] args) {

        Employee employee1 = new Employee("Daniel", 101, 5000);

        Employee employee2 = new HourlyEmployee(
                "Michael", 102, 25, 180);

        Employee employee3 = new CommissionEmployee(
                "Sarah", 103, 10000, 3000, 0.10);

        Employee employee4 = new Intern("Peter", 104);

        Employee[] staff = {
                employee1,
                employee2,
                employee3,
                employee4
        };

        System.out.println("===== EMPLOYEE DETAILS =====");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("\n===== TOTAL PAYROLL =====");
        System.out.println("Total Payroll: GHS "
                + Payroll.totalPayroll(staff));

        System.out.println("\n===== BONUS CALCULATIONS =====");

        System.out.println("10% Bonus: GHS "
                + Payroll.calculateBonus(employee1));

        System.out.println("20% Bonus: GHS "
                + Payroll.calculateBonus(employee1, 0.20));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}

