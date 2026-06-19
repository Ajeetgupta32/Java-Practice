package Assignment;

import java.util.Scanner;

class Shape {
    public double area() {
        return 0;
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() {
        return length * width;
    }
}

class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public void display() {
        System.out.println("Area of Circle is: " + area());
    }
}

public class Question_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the length: ");
        double length = input.nextDouble();

        System.out.print("Enter the width: ");
        double width = input.nextDouble();

        System.out.print("Enter the radius: ");
        double radius = input.nextDouble();

        Rectangle rectangle = new Rectangle(length, width);
        Circle circle = new Circle(radius);

        System.out.println("Area of Rectangle is: " + rectangle.area());
        circle.display();

        input.close();
    }
}
