package designpatterns.strategy;

public class Notification {
    NotificationStrategy notificationStrategy;

    public Notification(NotificationStrategy notificationStrategy) {
        this.notificationStrategy = notificationStrategy;
    }

    public void sendNotification(User user, String message) {
        notificationStrategy.sendNotification(user, message);
    }
}
