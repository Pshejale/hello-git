abstract class Shape {

    abstract double area();

//    abstract double perimeter();
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

//    @Override
//    double perimeter() {
//        return 2 * Math.PI * radius;
//    }
}

class Rectangle extends Shape{
    double length;

    Rectangle(double length){
        this.length=length;

    }
    @Override
    double area() {
        return length*length;
    }
}

public class AbstractionDemo {

    public static void main(String[] args) {

        Shape circle = new Circle(5);

        System.out.println("Area of Circle: " + circle.area());
//        System.out.println("Perimeter: " + circle.perimeter());

        Shape rectangle=new Rectangle(10.5);
        System.out.println("Area of Rectange:"+rectangle.area());
    }
}