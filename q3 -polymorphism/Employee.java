
// Acheampong Prince Ryan   22455191   Q3

public class Employee {

    private String name;
    private String staffId;
    private double monthlySalary;

    // Constructor
    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    // Calculate pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Get employee role
    public String getRole() {
        return "Salaried";
    }

    // Display employee information
    @Override
    public String toString() {
        return "Staff ID: " + getStaffId() +
               "\nName: " + getName() +
               "\nRole: " + getRole() +
               String.format("\nPay: GHS %.2f", calculatePay());
    }
}
