package polymorphism.overriding.notification;

public class UpdateNotificationService {
    public void sendNotification(Notification notification){
        notification.notifyUser();
    }
    public void sendAll(Notification[] notifications){
        for(Notification notification: notifications){
            notification.notifyUser();
        }
    }
}
