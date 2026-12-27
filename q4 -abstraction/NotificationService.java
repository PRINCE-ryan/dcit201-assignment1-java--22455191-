
// Acheampong Prince Ryan   22455191   Q4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    // Constructor
    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add notification
    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    // Send all notifications
    public double sendAll() {

        double totalCost = 0.0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications that are Schedulable
    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification instanceof Schedulable s &&
                    notification.isValidRecipient()) {

                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
