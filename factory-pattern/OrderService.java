package factory-pattern;

public class OrderService {
    // EmailNotification email = new EmailNotification();
    // SMSNotification sms = new SMSNotification();
    // //size grows
    // public void sendEmailNotification() {
    //     email.send();
       
    // }

    // public void sendSMSNotification() {
    //      sms.send();
    // }


    public void sendNotification() {
        List<Notification> notifications = NotificationFactory.sendNotification(new ArrayList<>(Arrays.asList("EMAIL", "SMS")));
        for(Notification notification: notifications) {
            notification.send();
        }
    }
}
