# dcit201-assignment1-java--22455191-

Acheampong Pirnce Ryan
22455191
https://github.com/PRINCE-ryan/dcit201-assignment1-java--22455191-.git

QUESTION 1:

1. Why There Is No setBalance() Method
The MoMoWallet class does not have a setBalance() method because the wallet balance should not be changed directly by users or other classes.

Instead, the balance can only be modified through controlled methods such as:

deposit() – adds money to the wallet.
withdraw() – removes money from the wallet after checking the PIN, balance and daily withdrawal limit.
transfer() – sends money from one wallet to another.
This helps protect the wallet balance and ensures that all transactions follow the required rules.

2. Why There Is No getPin() Method
The class does not have a getPin() method because the PIN is private and confidential information.

Providing a getter would allow other classes to retrieve the wallet owner's PIN. This could expose the PIN to unauthorized people and compromise the security of the wallet.

The PIN can only be used internally to verify withdrawals and change the existing PIN through the changePin() method.

3. What Could Go Wrong If Balance Were Public?
If the balance variable were public, any other class could access and modify it directly without using the approved wallet methods.



QUESTION 2:

1. Class Hierarchy Diagram

The transport fare system uses inheritance to avoid repeating common code.

text
                    Vehicle
                       |
          ---------------------------
          |            |            |
        Trotro        Taxi      IntercityBus
                                    |
                                  VipBus


Explanation:

Vehicle is the parent class containing registration number, capacity and base fare.
Trotro inherits from Vehicle and adds a route.
Taxi inherits from Vehicle and adds air-conditioning information.
IntercityBus inherits from Vehicle and adds a company name.
VipBus inherits from IntercityBus and adds Wi-Fi availability.
2. Attempting to Override getRegistrationNumber() in Taxi

In the Vehicle class, the getRegistrationNumber() method is declared as final.

java
public final String getRegistrationNumber() {
    return registrationNumber;
}


I attempted to override this method in the Taxi class using the following code:

java
@Override
public String getRegistrationNumber() {
    return "Taxi Registration: " + super.getRegistrationNumber();
}

Compiler Error

When I compiled the program, the Java compiler produced the following error:

text
Taxi.java:15: error: getRegistrationNumber() in Taxi
cannot override getRegistrationNumber() in Vehicle

    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error

Explanation of the Error

The error occurs because the getRegistrationNumber() method in the Vehicle class is declared using the final keyword.

In Java, a final method cannot be overridden by any subclass.

Therefore, the Taxi class cannot provide its own implementation of the getRegistrationNumber() method.

The purpose of declaring the method as final is to prevent subclasses from changing its implementation. This ensures that all vehicle types use the same method to access their registration numbers.

Conclusion

The final keyword prevents method overriding and helps maintain consistency in the inheritance hierarchy.

The Taxi class can still use the inherited getRegistrationNumber() method without overriding it.


Question 3 (EXPECTED OUTPUT):

========== STAFF PAYROLL SYSTEM ==========

Staff ID: ST001
Name: Ama Mensah
Role: Salaried
Pay: GHS 5000.00
--------------------------------

Staff ID: ST002
Name: Kwame Boateng
Role: Hourly
Pay: GHS 4750.00
--------------------------------

Staff ID: ST003
Name: Akosua Asante
Role: Commission
Pay: GHS 4000.00
--------------------------------

Staff ID: ST004
Name: Kofi Owusu
Role: Intern
Pay: GHS 1200.00
--------------------------------

========== TOTAL PAYROLL ==========

Total Payroll: GHS 14950.00

========== BONUS CALCULATIONS ==========

Default Bonus (10%): GHS 500.00
Custom Bonus (15%): GHS 750.00

========== EMPLOYEE DESCRIPTIONS ==========

Ama Mensah receives a fixed monthly salary.
Kwame Boateng worked 180.0 hours.
Akosua Asante made sales worth GHS 20000.00
Kofi Owusu receives a fixed stipend.

========== END OF PAYROLL REPORT ==========


Question 3: Polymorphism – Staff Payroll
1. Project Description

This project implements a staff payroll system using Java inheritance and polymorphism.

The system handles four types of employees:

Salaried employees
Hourly employees
Commission employees
Interns

Each employee type calculates its pay differently, but all employees are stored and processed using one Employee[] array.

2. Class Hierarchy Diagram
text
                  Employee
                      |
          ---------------------------
          |            |            |
     HourlyEmployee  CommissionEmployee  Intern

Explanation
Employee is the parent class containing the common employee information
HourlyEmployee inherits from Employee and calculates pay based on hours worked and overtime.
CommissionEmployee inherits from Employee and calculates pay using a base salary and commission on sales.
Intern inherits from Employee and receives a fixed stipend of GHS 1,200.
3. Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class.

The calculateBonus() method has two versions:

java
public static double calculateBonus(Employee e) {
    return e.calculatePay() * 0.10;
}

java
public static double calculateBonus(Employee e, double percent) {
    return e.calculatePay() * (percent / 100);
}


The first method calculates a default bonus of 10%, while the second allows the user to specify a bonus percentage.

Java determines which method to call based on the number of arguments supplied.

This is called compile-time polymorphism because the compiler determines the appropriate method during compilation.

4. Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The subclasses override methods such as:

calculatePay()
getRole()

Each employee type provides its own implementation of these methods.

For example:

HourlyEmployee calculates pay using normal hours and overtime.
CommissionEmployee calculates pay using base salary and commission.
Intern receives a fixed stipend.

The PayrollTest class stores all employees in one Employee[] array:

java
Employee[] staff = {
    new Employee("Ama Mensah", "ST001", 5000),
    new HourlyEmployee("Kwame Boateng", "ST002", 25, 180),
    new CommissionEmployee("Akosua Asante", "ST003", 3000, 20000, 0.05),
    new Intern("Kofi Owusu", "ST004")
};


When the program calls:

java
for (Employee employee : staff) {
    System.out.println(employee);
}


Java automatically executes the appropriate overridden methods for each actual employee object.

This is called run-time polymorphism because the method implementation is selected at run time.

5. Why Each Employee Prints the Correct Role

Although the array type is Employee[], it contains objects of different subclasses.

Each subclass overrides the getRole() method:

Employee returns "Salaried".
HourlyEmployee returns "Hourly".
CommissionEmployee returns "Commission".
Intern returns "Intern".

The toString() method in Employee calls getRole() and calculatePay() instead of accessing the fields directly.

Java uses dynamic method dispatch to execute the overridden methods belonging to the actual object.

Therefore, each employee displays the correct role and pay even though all employees are stored in an Employee[] array.

6. Conclusion

This project demonstrates important object-oriented programming concepts in Java, including:

Inheritance
Method overriding
Method overloading
Compile-time polymorphism
Run-time polymorphism
Encapsulation
Pattern matching using instanceof

The payroll system reduces code duplication and allows different employee types to be processed using a common parent class.

It also demonstrates how polymorphism makes Java programs easier to maintain, extend and manage.

