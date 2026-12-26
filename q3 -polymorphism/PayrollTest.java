
// Acheampong Prince Ryan   22455191   Q3

public class PayrollTest {

    public static void main(String[] args) {

        // Create employees
        Employee[] staff = {

            new Employee("Ama Mensah", "ST001", 5000),

            new HourlyEmployee(
                    "Kwame Boateng", "ST002", 25, 180
            ),

            new CommissionEmployee(
                    "Akosua Asante", "ST003", 3000, 20000, 0.05
            ),

            new Intern("Kofi Owusu", "ST004")
        };

        // Print employee details
        System.out.println("========== STAFF PAYROLL SYSTEM ==========");

        for (Employee employee : staff) {

            System.out.println("\n" + employee);
            System.out.println("--------------------------------");
        }

        // Total payroll
        System.out.println("\n========== TOTAL PAYROLL ==========");

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Bonus calculations
        System.out.println("\n========== BONUS CALCULATIONS ==========");

        System.out.printf("Default Bonus (10%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("Custom Bonus (15%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        // Describe all employees
        System.out.println("\n========== EMPLOYEE DESCRIPTIONS ==========");

        for (Employee employee : staff) {
            Payroll.describe(employee);
        }

        System.out.println("\n========== END OF PAYROLL REPORT ==========");
    }
}
