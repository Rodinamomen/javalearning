package designpatterns.strategy;

public abstract class MessageFormatterStrategy {
     String type;
     MessageFormatterStrategy(String type) {
         this.type = type;
     }

    public String getType() {
        return type;
    }

    abstract public void formatMessage(String message);
}