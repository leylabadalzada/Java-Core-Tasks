public class SMSNotification extends Notification {
    public String number;
    public SMSNotification(String number, String recipient, String message) {
        super(recipient, message);
        this.number = number;
    }

    @Override
    public void send() {
        System.out.println("Notification sent to " + number);
    }

    @Override
    public void showNotification() {
        System.out.println(recipient + ": " + message);
    }
}
