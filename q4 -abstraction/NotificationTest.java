
// Acheampong Prince Ryan   22455191   Q4

public class NotificationTest {

    public static void main(String[] args) {

        // Create notification service
        NotificationService service = new NotificationService();

        // Create a long SMS message (200 characters)
        StringBuilder longMessage = new StringBuilder();

        for (int i = 0; i < 200; i++) {
            longMessage.append("A");
        }

        // 1. Valid SMS notification
        Notification sms = new SmsNotification(
                "0241234567",
                "Your examination results are ready."
        );

        // 2. SMS longer than 160 characters
        Notification longSms = new SmsNotification(
                "0559876543",
                longMessage.toString()
        );

        // 3. Valid email notification
        Notification email = new EmailNotification(
                "student@gmail.com",
                "Your registration has been completed successfully."
        );

        // 4. Valid push notification
        Notification push = new PushNotification(
                "tok_123456789",
                "You have a new announcement from the faculty."
        );

        // 5. Invalid recipient
        Notification invalidEmail = new EmailNotification(
                "studentgmail.com",
                "This notification has an invalid email address."
        );

        // Add notifications to service
        service.add(sms);
        service.add(longSms);
        service.add(email);
        service.add(push);
        service.add(invalidEmail);

        // Send all notifications
        System.out.println("========== NOTIFICATION SERVICE ==========");

        System.out.println("\n========== SENDING NOTIFICATIONS ==========");

        double totalCost = service.sendAll();

        // Display total cost
        System.out.println("\n========== TOTAL NOTIFICATION COST ==========");

        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        // Schedule notifications
        System.out.println("\n========== SCHEDULING NOTIFICATIONS ==========");

        service.scheduleAll("2026-12-28 09:00");

        System.out.println("\n========== END OF REPORT ==========");
    }
}
