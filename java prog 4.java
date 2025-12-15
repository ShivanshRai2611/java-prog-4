import java.util.Scanner;


abstract class Shape {
    int a, b;

   
    Shape(int a, int b) {
        this.a = a;
        this.b = b;
    }

   
    abstract void printArea();
}


class Rectangle extends Shape {

    Rectangle(int length, int breadth) {
        super(length, breadth);
    }

   
    void printArea() {
        System.out.println("Area of Rectangle = " + (a * b));
    }
}


class Triangle extends Shape {

    Triangle(int base, int height) {
        super(base, height);
    }

 
    void printArea() {
        System.out.println("Area of Triangle = " + (0.5 * a * b));
    }
}


class Circle extends Shape {

    Circle(int radius) {
        super(radius, 0);
    }

 
    void printArea() {
        System.out.println("Area of Circle = " + (3.14 * a * a));
    }
}


public class ShapeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length and breadth of rectangle: ");
        int l = sc.nextInt();
        int br = sc.nextInt();
        Shape rect = new Rectangle(l, br);
        rect.printArea();

       
        System.out.print("Enter base and height of triangle: ");
        int base = sc.nextInt();
        int height = sc.nextInt();
        Shape tri = new Triangle(base, height);
        tri.printArea();

       
        System.out.print("Enter radius of circle: ");
        int r = sc.nextInt();
        Shape cir = new Circle(r);
        cir.printArea();

        sc.close();
    }
}
