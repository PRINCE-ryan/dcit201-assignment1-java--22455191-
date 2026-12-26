
// Acheampong Prince Ryan   22455191   Q1
public class WallletTest {
    
public static void main(String[] args) {

        // Create two wallets using the 3-argument constructor
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
                "Kwame Boateng", "0559876543", "5678"
        );

    
        // 1. Valid deposit

        System.out.println(wallet1.deposit(6000)
                ? "Successful deposit"
                : "Deposit failed");

        // 2. Invalid deposit

        System.out.println(wallet1.deposit(-500)
                ? "Successful deposit"
                : "Deposit failed: Invalid amount");

        // 3. Withdrawal with wrong PIN

        System.out.println(wallet1.withdraw(500, "9999")
                ? "Successful withdrawal"
                : "Withdrawal failed: Incorrect PIN");

        // 4. Successful withdrawal

        System.out.println(wallet1.withdraw(1000, "1234")
                ? "Successful withdrawal"
                : "Withdrawal failed");

        // 5. Transfer between the two wallets

        System.out.println(wallet1.transfer(wallet2, 1500, "1234")
                ? "Transfer successful"
                : "Transfer failed");

        // 6. Withdrawal larger than the balance

        System.out.println(wallet1.withdraw(10000, "1234")
                ? "Successful withdrawal"
                : "Withdrawal failed: Insufficient balance");

        // 7. Withdrawal that breaks the daily limit

        System.out.println(wallet1.withdraw(4000, "1234")
                ? "Successful withdrawal"
                : "Withdrawal failed: Daily limit exceeded");

        // 8. Change PIN

        System.out.println(wallet1.changePin("1234", "4321")
                ? "PIN changed successfully"
                : "PIN change failed");

        // Test the new PIN

        System.out.println(wallet1.withdraw(100, "4321")
                ? "New PIN works correctly"
                : "New PIN failed");

        // 9. Invalid phone number

        try {
            MoMoWallet wallet3 = new MoMoWallet(
                    "Invalid User", "024123", "1111"
            );

            System.out.println(wallet3);

        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        // Print both wallets at the end

        System.out.println(wallet1);
        System.out.println(wallet2);

        // Display transaction counts

        System.out.println("Ama's transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Kwame's transactions: "
                + wallet2.getTransactionCount());
}
}
