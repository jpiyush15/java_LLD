package polymorphism.overriding.notification;

public class NotificationService {
    public void sendNotification(Notification notification){
        notification.notifyUser();
    }
    public void sendNotification(EmailNotification notification){
        notification.notifyUser();
    }
    public void sendNotification(SMSNotification notification){
        notification.notifyUser();
    }
    public void sendAll(Notification[] notifications,
                        SMSNotification[] smsNotification,
                         EmailNotification[] emailNotification){
        for(Notification notification :notifications){
            notification.notifyUser();
        }
        for(SMSNotification notification : smsNotification){
            notification.notifyUser();
        }
        for(EmailNotification notification :emailNotification){
            notification.notifyUser();
        }

    }
}
