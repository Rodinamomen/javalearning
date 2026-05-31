package designpatterns.strategy;

public class XmlMessage extends MessageFormatterStrategy {
    XmlMessage() {
        super("XmlMessage");
    }

    @Override
    public void formatMessage(String message) {
        System.out.println(message);
    }
}
