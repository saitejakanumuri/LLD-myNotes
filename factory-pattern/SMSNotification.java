package factory-pattern;

public class SMSNotification implements Notification {
    public void send() {
        System.out.println("Sending Email");
    }
}
