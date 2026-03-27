package day5;

public class Rectangle {

    int length;
    int width;
    Rectangle() {
        this.length = 1;
        this.width = 1;
    }
    Rectangle(int side) {
        this.length = side;
        this.width = side;
    }
    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }
    void display() {
        System.out.println("Length: " + length + ", Width: " + width);
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5);
        Rectangle r3 = new Rectangle(10, 4);
        r1.display();
        r2.display();
        r3.display();
    }
}
