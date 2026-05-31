package designpatterns.prototype;

public class GUIButton extends Button {

    public GUIButton(String color, String content, String yPos, String xPos) {
        super(color,content, yPos, xPos);
    }

    @Override
    public GUIButton clone() {
        return new GUIButton(this.color, this.content, this.yPos, this.xPos);
    }
}
