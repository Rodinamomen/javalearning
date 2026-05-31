package designpatterns.prototype;
// like color, content, xPosition, and yPosition.
public abstract class Button {
    String color;
    String content;
    String xPos;
    String yPos;

    public Button(String color, String content, String yPos, String xPos) {
        this.color = color;
        this.content = content;
        this.yPos = yPos;
        this.xPos = xPos;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setxPos(String xPos) {
        this.xPos = xPos;
    }

    public void setyPos(String yPos) {
        this.yPos = yPos;
    }

    public String getColor() {
        return color;
    }

    public String getContent() {
        return content;
    }

    public String getyPos() {
        return yPos;
    }

    public String getxPos() {
        return xPos;
    }
    public abstract Button clone();
}
