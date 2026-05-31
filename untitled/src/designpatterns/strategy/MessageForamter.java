package designpatterns.strategy;

public class MessageForamter {
    MessageFormatterStrategy strategy;
    public MessageForamter(MessageFormatterStrategy strategy) {
        this.strategy = strategy;
    }
    public void formatMessage(String message) {
        strategy.formatMessage(message);
    }

    public MessageFormatterStrategy getStrategy() {
        return strategy;
    }
}
