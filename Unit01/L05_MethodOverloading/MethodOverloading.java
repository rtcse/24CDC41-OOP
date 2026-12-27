public class MethodOverloading {
    static int area(int side) { return side * side; }
    static int area(int length, int breadth) { return length * breadth; }
    static double area(double radius) { return Math.PI * radius * radius; }
    public static void main(String[] args) {
        System.out.println("Square=" + area(4));
        System.out.println("Rectangle=" + area(4, 6));
        System.out.printf("Circle=%.2f%n", area(2.0));
    }
}
