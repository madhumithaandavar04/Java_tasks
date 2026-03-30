
import java.util.List;
import java.util.Scanner;
import java.util.Collections;
import java.util.ArrayList;
import java.lang.Math;

abstract class Shape {
    abstract double calculateArea();

    abstract double calculatePerimeter();

}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    /**
     * calculate the circle area
     */
    @Override
    double calculateArea() {
        return Math.PI * radius * radius;

    }

    /**
     * calculate the circle perimeter
     */
    @Override
    double calculatePerimeter() {

        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double l, double w) {
        this.length = l;
        this.width = w;

    }

    /**
     * calculate the area of the rectangle
     */
    @Override
    double calculateArea() {
        return length * width;
    }

    /**
     * calculate the perimeter of the rectangle
     */
    @Override
    double calculatePerimeter() {
        return (0.5 * (length + width));

    }

}

class Triangle extends Shape {
    double height, base, sideA, sideB;

    Triangle(double h, double b, double s1, double s2) {
        this.height = h;
        this.base = b;
        this.sideA = s1;
        this.sideB = s2;

    }

    @Override

    /**
     * calculate the traingle's area
     */
    double calculateArea() {
        return 0.5 * base * height;
    }

    /**
     * calculate the traingle's perimeter
     */
    double calculatePerimeter() {
        return base + sideA + sideB;
    }
}

public class Shapes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------Circle---------");
        System.out.println("Enter radius for circle:");
        String InputRadius = sc.nextLine();
        Double radius = Double.parseDouble(InputRadius);
        Shape circle = new Circle(radius);
        System.out.printf("Perimeter : %.2f \n", circle.calculatePerimeter());
        System.out.printf("Area: %.2f \n", circle.calculateArea());
        System.out.println("--------Rectangle---------");
        System.out.println("Enter length of the rectangle:");
        int length = sc.nextInt();
        System.out.println("Enter width of the rectangle:");
        int width = sc.nextInt();
        Shape rectangle = new Rectangle(length, width);
        System.out.printf("Perimeter : %.2f \n", rectangle.calculatePerimeter());
        System.out.printf("Area: %.2f \n", rectangle.calculateArea());
        System.out.println("--------Triangle---------");
        System.out.println("Enter height of the triangle:");
        int height = sc.nextInt();
        System.out.println("Enter base of the triangle:");
        int base = sc.nextInt();
        System.out.println("Enter side1 of the triangle:");
        int s1 = sc.nextInt();
        System.out.println("Enter side2 of the triangle:");
        int s2 = sc.nextInt();
        Shape triangle = new Triangle(height, base, s1, s2);
        System.out.printf("Perimeter : %.2f \n", triangle.calculatePerimeter());
        System.out.printf("Area: %.2f \n", triangle.calculateArea());
        ArrayList<Shape> shapes = new ArrayList<>(List.of(circle, rectangle, triangle));
        ArrayList<Double> areas = new ArrayList<>();
        for (Shape shape : shapes) {
            areas.add(shape.calculateArea());
        }
        double maxArea = Collections.max(areas);
        System.out.printf("maximum area is %.2f", maxArea);
        sc.close();
    }

}
