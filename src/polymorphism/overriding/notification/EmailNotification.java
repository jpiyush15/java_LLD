package polymorphism.overriding.notification;

public class EmailNotification extends Notification {
    public void notifyUser(){
        System.out.println(" Notify user via Email");
    }
}
