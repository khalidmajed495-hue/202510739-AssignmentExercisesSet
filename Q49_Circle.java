class Circle {
    private double radius;

    Circle(double radius) {
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius >= 0) {
            this.radius = radius;
        } else {
            System.out.println("Radius cannot be negative.");
        }
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

public class Q49_Circle {
    public static void main(String[] args) {
        Circle circle1 = new Circle(5);
        Circle circle2 = new Circle(3);

        System.out.println("Circle 1 radius: " + circle1.getRadius());
        System.out.println("Circle 1 area: " + circle1.calculateArea());

        System.out.println("Circle 2 radius: " + circle2.getRadius());
        System.out.println("Circle 2 area: " + circle2.calculateArea());
    }
}
