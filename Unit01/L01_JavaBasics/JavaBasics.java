public class JavaBasics {
    public static void main(String[] args) {
        int radius = 5;
        double area = Math.PI * radius * radius;
        System.out.printf("Area = %.2f%n", area);
        System.out.println("int division = " + 5 / 2);
        System.out.printf("double division = %.2f%n", 5 / 2.0);
        boolean eligible = radius >= 5 && radius <= 10;
        System.out.println("In range? " + eligible);
    }
}
