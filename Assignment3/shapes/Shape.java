class Shapes {
    double radius;
    double length;
    double breadth;
    double base;
    double height;

    Shapes(double r) {
        radius = r;
    }

    Shapes(double l, double b) {
        length = l;
        breadth = b;
    }

    Shapes(double b, double h, boolean isTriangle) {
        base = b;
        height = h;
    }
    double area(double r) {
        double ar = Math.PI * r * r;
        return ar;
    }

    double area(double l, double b) {
        double ar = l * b;
        return ar;
    }

    double area(double b, double h, boolean isTriangle) {
        double ar = 0.5 * b * h;
        return ar;  
    }
}

public class Shape {
    public static void main(String[] args) {
        Shapes circle = new Shapes(5);
        System.out.println("Area of Circle: " + circle.area(5));

        Shapes rectangle = new Shapes(4, 6);
        System.out.println("Area of Rectangle: " + rectangle.area(4, 6));

        Shapes triangle = new Shapes(3, 8, true);
        System.out.println("Area of Triangle: " + triangle.area(3, 8, true));
    }
}