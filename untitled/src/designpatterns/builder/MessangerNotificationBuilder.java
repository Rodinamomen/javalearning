package designpatterns.builder;

import java.util.List;

public class MessangerNotificationBuilder implements NotificationBuilder{
    private String content;
    private String sender;
    private String recipient;
    private String timeStamp;
    private List<String> attachements;
    private String theme;

    public String getContent() {
        return content;
    }

    public String getSender() {
        return sender;
    }

    public String getRecipient() {
        return recipient;
    }

    public List<String> getAttachements() {
        return attachements;
    }

    public String getTheme() {
        return theme;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public MessangerNotificationBuilder setAttachements(List<String> attachements) {
        this.attachements = attachements;
        return this;
    }

    public MessangerNotificationBuilder setTheme(String theme) {
        this.theme = theme;
        return this;
    }

    @Override
    public MessangerNotificationBuilder setContent(String content) {
        this.content = content;
        return this;
    }

    @Override
    public MessangerNotificationBuilder setSender(String sender) {
         this.sender = sender;
        return this;
    }

    @Override
    public MessangerNotificationBuilder setRecipient(String recipient) {
        this.recipient = recipient;
        return this;
    }

    @Override
    public MessangerNotificationBuilder setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
        return this;
    }
    public MesangerNotification build(){
        return new MesangerNotification(this);
    }
}
