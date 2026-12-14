public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(8.0, 5.0);
        System.out.println("Area = " + rectangle.calculateArea());
    }
}

class Rectangle {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double calculateArea() {
        return length * width;
    }
}
