package designpatterns.strategy;

public class Email implements NotificationStrategy {
    @Override
    public void sendNotification(User user, String message) {
        System.out.println(message);
    }
}
