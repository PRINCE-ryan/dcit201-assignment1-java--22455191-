
// Acheampong Prince Ryan   22455191   Q3

public class Payroll {

    // a) Calculate total payroll
    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // b) Calculate bonus (10% by default)
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Overloaded method with custom percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    // c) Describe employee using pattern matching
    public static void describe(Employee e) {

        if (e instanceof HourlyEmployee h) {

            System.out.println(e.getName() +
                    " worked " + h.getHoursWorked() + " hours.");

        } else if (e instanceof CommissionEmployee c) {

            System.out.println(e.getName() +
                    " made sales worth GHS " +
                    String.format("%.2f", c.getSalesTotal()));

        } else if (e instanceof Intern) {

            System.out.println(e.getName() +
                    " receives a fixed stipend.");

        } else {

            System.out.println(e.getName() +
                    " receives a fixed monthly salary.");
        }
    }
}
