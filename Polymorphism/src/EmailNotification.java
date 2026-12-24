public class EmailNotification extends Notification {
    public String email;
    public EmailNotification(String email, String recipient, String message) {
        super(recipient, message);
        this.email = email;
    }

    @Override
    public void send() {
        System.out.println("Notification sent to " + email);
    }
}
