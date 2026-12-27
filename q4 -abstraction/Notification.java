// Acheampong Prince Ryan   22455191   Q4

public abstract class Notification {

    private final String recipient;
    private final String message;

    // Constructor
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Getters
    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Abstract methods
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // Send notification
    public final String send() {

        if (!isValidRecipient()) {
            return "Notification failed: Invalid recipient - " + recipient;
        }

        String preview;

        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        } else {
            preview = message;
        }

        return "Channel: " + getChannel() +
               " | Recipient: " + recipient +
               " | Message: " + preview +
               String.format(" | Cost: GHS %.2f", getCost());
    }
}
