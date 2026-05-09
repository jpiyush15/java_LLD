package polymorphism.overriding.notification;

public class Client {
    public static void main(String[] args) {
//        NotificationService notificationService = new NotificationService();
//        Notification notification = new Notification();
//        notificationService.sendNotification(notification);
//        Notification emailNotification = new EmailNotification();
//        notificationService.sendNotification(emailNotification);
//        Notification smsNotification = new SMSNotification();
//        notificationService.sendNotification(smsNotification);
        UpdateNotificationService updateNotificationService = new UpdateNotificationService();
        Notification[] notifications = {new Notification(), new SMSNotification(), new EmailNotification(),new SMSNotification()};
        updateNotificationService.sendAll(notifications);

    }
}
