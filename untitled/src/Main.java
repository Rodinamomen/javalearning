import designpatterns.prototype.Button;
import designpatterns.prototype.GUIButton;

class Robot {
    int x, y;

    public void moveRight(int steps) {
        x += steps;
        // x=3
    }

    public void moveUp(int steps) {
        y += steps;
        // y=2
        // y=4
    }

    public void moveLeft(int steps) {
        x -= steps;
        // x=0
        if (x < 0) {
            x = 0;
        }
    }

    public void moveDown(int steps) {
        y -= steps;
        if (y < 0) {
            y = 0;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Button b1 = new GUIButton("color", "content", "s","y");
        Button b2 = b1.clone();
        b2.setColor("red");
        System.out.println(b1.getColor());
        System.out.println(b2.getColor());

    }
}

class BankAccount {
    String name;
    int balance;
    static double interest;

    BankAccount(String name, int balance) {
        this.name = name;
        this.balance = balance;
    }

    static void interest(double interest) {

    }
}