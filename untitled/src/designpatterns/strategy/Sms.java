package designpatterns.strategy;

public class Sms implements NotificationStrategy {
    @Override
    public void sendNotification(User user, String message) {
        System.out.println(message);
    }
}
