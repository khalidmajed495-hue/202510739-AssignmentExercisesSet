class Rectangle {
    double length;
    double width;

    double calculateArea() {
        return length * width;
    }
}

public class Q42_RectangleArea {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        rectangle.length = 5;
        rectangle.width = 3;

        System.out.println("Area = " + rectangle.calculateArea());
    }
}
