public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        int at = getRecipient().indexOf("@");
        int dot = getRecipient().lastIndexOf(".");
        return at > 0 && dot > at + 1 && dot < getRecipient().length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule email: Invalid recipient";
        }
        return "Email scheduled for " + dateTime
                + " to " + getRecipient();
    }
}