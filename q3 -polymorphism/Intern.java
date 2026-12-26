
// Acheampong Prince Ryan   22455191   Q3

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
