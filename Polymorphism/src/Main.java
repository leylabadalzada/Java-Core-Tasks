//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Notification[] notifications = {
                new SMSNotification("+994 99 554 77 78", "John Doe", "Verify your number. Your OTP: 1234"),
                new SMSNotification("+994 55 554 45 54", "John Doe", "Verify your number. Your OTP: 3456"),
                new EmailNotification("john@gmail.com", "John Doe", "Verify your email. Your OTP 123456"),
                new EmailNotification("doe@gmail.com", "John Doe", "Verify your email. Yout OTP 456789")
        };

        for(Notification notification : notifications){
            notification.send();
            notification.showNotification();
        }
    }
}