package designpatterns.builder;

import java.util.List;

public class MesangerNotification {
    private String content;
    private String sender;
    private String recipient;
    private String timeStamp;

    public String getContent() {
        return content;
    }

    public String getSender() {
        return sender;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public List<String> getAttachements() {
        return attachements;
    }

    public String getTheme() {
        return theme;
    }

    public String getRecipient() {
        return recipient;
    }

    private List<String> attachements;
    private String theme;

     MesangerNotification(MessangerNotificationBuilder builder) {
        this.content = builder.getContent();
        this.sender = builder.getSender();
        this.recipient = builder.getRecipient();
        this.timeStamp = builder.getTimeStamp();
        this.attachements = builder.getAttachements();
        this.theme = builder.getTheme();
    }
}
