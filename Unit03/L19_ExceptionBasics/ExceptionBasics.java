public class ExceptionBasics {
    public static void main(String[] args) {
        int divisor = 0;
        try {
            System.out.println(20 / divisor);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        } finally {
            System.out.println("Cleanup");
        }
        System.out.println("Program continues");
    }
}
