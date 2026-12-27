public class DynamicDispatch {
    static class Shape { double area() { return 0; } }
    static class Circle extends Shape {
        double r;
        Circle(double r) { this.r = r; }
        @Override double area() { return Math.PI * r * r; }
    }
    static class Rectangle extends Shape {
        double l, b;
        Rectangle(double l, double b) { this.l = l; this.b = b; }
        @Override double area() { return l * b; }
    }
    public static void main(String[] args) {
        Shape[] shapes = {new Circle(2), new Rectangle(3, 4)};
        for (Shape s : shapes)
            System.out.printf("%s area=%.2f%n", s.getClass().getSimpleName(), s.area());
    }
}
