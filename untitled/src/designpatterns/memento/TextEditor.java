package designpatterns.memento;


import java.util.Stack;

public class TextEditor {
    public String content;
    public Stack<String> prevState;
    public Stack<String> nextState;

    public TextEditor() {
        this.prevState = new Stack<>();
        this.nextState = new Stack<>();
        this.content = "";
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void save() {
        prevState.push(content);
        nextState.clear();
    }
    public String undo() {
        if (!prevState.isEmpty()) {
            nextState.push(content);
            content = prevState.pop();
            return content;
        }
        return null;
    }
    public String redo() {
        if(!nextState.isEmpty()) {
            prevState.push(content);
            content = nextState.pop();
            return content;
        }
        return null;
    }

}
