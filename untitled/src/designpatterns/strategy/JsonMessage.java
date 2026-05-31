package designpatterns.strategy;

public class JsonMessage extends MessageFormatterStrategy {

    JsonMessage() {
        super("JsonMessage");
    }

    @Override
    public void formatMessage(String message) {
        System.out.println(message);
    }
}
