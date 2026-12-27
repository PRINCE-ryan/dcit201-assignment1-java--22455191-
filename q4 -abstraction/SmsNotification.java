// Acheampong Prince Ryan   22455191   Q4

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null &&
               getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int characters = getMessage().length();

        int parts = (characters + 159) / 160;

        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule SMS: Invalid phone number";
        }

        return "SMS scheduled for " + getRecipient() +
               " at " + dateTime;
    }
}
