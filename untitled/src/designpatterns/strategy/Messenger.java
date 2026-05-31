package designpatterns.strategy;

public class Messenger implements NotificationStrategy {
    @Override
    public void sendNotification(User user, String message) {
        System.out.println(message);
    }
}
