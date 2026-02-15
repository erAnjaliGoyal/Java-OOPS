abstract class Shape {
    public abstract void area();
    public abstract void perimeter();
}

class Circle extends Shape {
    private double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public void area() {
        System.out.println("Area of circle is: " + (3.14 * radius * radius));
    }
    @Override
    public void perimeter() {
        System.out.println("Perimeter of circle is: " + (2 * 3.14 * radius));
    }
}

class Main {
    public static void main(String[] args) {
        Circle c = new Circle(2.5);
        c.area();
        c.perimeter();
    }
}