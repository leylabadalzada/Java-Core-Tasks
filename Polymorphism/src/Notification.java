public class Notification {
    public String recipient;
    public String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public void send(){
        System.out.println("Notify...");
    }

    public void showNotification(){
        System.out.println(recipient + ": " + message);
    }
}
