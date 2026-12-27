# dcit201-assignment1-java--22455191-

Acheampong Pirnce Ryan
22455191
https://github.com/PRINCE-ryan/dcit201-assignment1-java--22455191-.git

QUESTION 1:

EXPECTED OUTPUT:

========== MOMO WALLET TESTING ==========

1. Valid Deposit:
Successful deposit

2. Invalid Deposit:
Deposit failed: Invalid amount

3. Withdrawal with Wrong PIN:
Withdrawal failed: Incorrect PIN

4. Successful Withdrawal:
Successful withdrawal

5. Transfer Between Wallets:
Transfer successful

6. Withdrawal Larger Than Balance:
Withdrawal failed: Insufficient balance

7. Daily Withdrawal Limit:
Withdrawal failed: Daily limit exceeded

8. Change PIN:
PIN changed successfully

Testing New PIN:
New PIN works correctly

9. Invalid Phone Number:
Error caught: Phone number must be 10 digits starting with 0

========== FINAL WALLET DETAILS ==========

Ama Mensah (024****567): GHS 3600.00
Kwame Boateng (055****543): GHS 1500.00

========== TRANSACTION COUNTS ==========

Ama's transactions: 4
Kwame's transactions: 1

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

========== TRANSPORT FARE SYSTEM ==========

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Accra
Fare for 20 km: GHS 21.00

Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-2345-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00

Reg: VIP-7890-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Available
Fare for 20 km: GHS 120.00

========== END OF REPORT ==========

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


Question 4:

EXPEXTED OUTPUT:

========== NOTIFICATION SERVICE ==========

========== SENDING NOTIFICATIONS ==========

Channel: SMS | Recipient: 0241234567 |
Message: Your examination results ... | Cost: GHS 0.05

Channel: SMS | Recipient: 0559876543 |
Message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10

Channel: Email | Recipient: student@gmail.com |
Message: Your registration has been ... | Cost: GHS 0.00

Channel: Push Notification | Recipient: tok_123456789 |
Message: You have a new announcement ... | Cost: GHS 0.00

Notification failed: Invalid recipient - studentgmail.com

========== TOTAL NOTIFICATION COST ==========

Total Cost: GHS 0.15

========== SCHEDULING NOTIFICATIONS ==========

SMS scheduled for 0241234567 at 2026-12-28 09:00
SMS scheduled for 0559876543 at 2026-12-28 09:00
Email scheduled for student@gmail.com at 2026-12-28 09:00

========== END OF REPORT ==========



Question 4: Abstraction – Student Notification Service
1. Project Description

This project implements a student notification service using Java abstraction and interfaces.

The system sends notifications through three different channels:

SMS notifications
Email notifications
Push notifications

The program uses an abstract Notification class to define the common behaviour of all notification types.

2. Class Hierarchy Diagram
text
                 Notification (Abstract)
                         |
            ---------------------------
            |            |            |
       SmsNotification  EmailNotification  PushNotification
            |            |
            |            |
       Schedulable    Schedulable
        (Interface)   (Interface)

Explanation
Notification is the abstract parent class containing the recipient, message and common notification methods.
SmsNotification extends Notification and implements Schedulable.
EmailNotification extends Notification and implements Schedulable.
PushNotification extends Notification but does not implement Schedulable.
Schedulable is an interface that defines the scheduling behaviour.
3. Attempting to Create an Object of Notification

I attempted to create an object directly from the Notification abstract class inside the main method.

The code used was:

java
Notification notification = new Notification(
    "0241234567",
    "Your examination results are ready."
);

Compiler Error

The Java compiler produces an error similar to:

text
Notification.java: error: Notification is abstract;
cannot be instantiated

Notification notification = new Notification(
                            ^
1 error

Explanation

The error occurs because Notification is declared as an abstract class using the abstract keyword.

In Java, abstract classes cannot be instantiated directly.

An abstract class can contain abstract methods that do not have implementations. Subclasses must provide implementations for these methods.

In this project, Notification contains three abstract methods:

getChannel()
isValidRecipient()
getCost()

The subclasses provide their own implementations of these methods.

Therefore, objects should be created from SmsNotification, EmailNotification or PushNotification instead of directly creating a Notification object.

4. Why Notification Is an Abstract Class

Notification is an abstract class because all notification types share common properties and behaviour.

These include:

Recipient
Message
getRecipient()
getMessage()
send()

However, different notification channels have different ways of validating recipients, calculating costs and identifying their channels.

For example:

SMS charges GHS 0.05 for every 160 characters or part thereof.
Email notifications are free.
Push notifications are also free.

An abstract class allows the common code to be written once while requiring each subclass to implement its own specific behaviour.

5. Why Schedulable Is an Interface

Schedulable is an interface because scheduling is a behaviour that can be provided by different types of notifications.

It declares the method:

java
String schedule(String dateTime);


Both SmsNotification and EmailNotification implement this interface because they support scheduling.

PushNotification does not implement Schedulable because it is not required to support scheduling.

An interface allows classes to implement a common behaviour without forcing every notification type to support it.

6. Difference Between an Abstract Class and an Interface
Abstract Class	Interface
Can contain instance variables.	Primarily defines a contract for behaviour.
Can have constructors.	Does not have normal constructors.
Can contain abstract and implemented methods.	Can declare abstract methods and also provide default or static methods.
A class extends an abstract class.	A class implements an interface.
Used for shared state and behaviour.	Used to define common capabilities.
7. Conclusion

This project demonstrates abstraction through the Notification abstract class and the Schedulable interface.

The abstract class provides common notification functionality, while the subclasses implement the specific requirements of SMS, email and push notifications.

The interface allows only supported notification types to provide scheduling functionality.

This makes the program easier to maintain, extend and manage because the notification service works with the general Notification type instead of depending on individual notification implementations.




I USED AN AI TOOL TO EXPLAIN CONCEPTS AND ERROR MESSAGES. I also used it to generate a portion of the documentation. 