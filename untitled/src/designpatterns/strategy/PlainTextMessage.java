package designpatterns.strategy;

public class PlainTextMessage extends MessageFormatterStrategy {

    PlainTextMessage() {
        super("PlainTextMessage");
    }

    @Override
    public void formatMessage(String message) {
        System.out.println(message);
    }
}
