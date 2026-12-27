public class MultipleCatch {
    static void divide(String text) {
        try {
            int n = Integer.parseInt(text);
            System.out.println("Result=" + 14 / n);
        } catch (NumberFormatException e) {
            System.out.println("Input not an integer");
        } catch (ArithmeticException e) {
            System.out.println("Zero divisor");
        }
    }
    public static void main(String[] args) {
        divide("abc"); divide("0"); divide("7");
    }
}
