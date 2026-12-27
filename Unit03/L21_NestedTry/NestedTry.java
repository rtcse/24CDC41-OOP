public class NestedTry {
    public static void main(String[] args) {
        try {
            int divisor = 0;
            try {
                System.out.println(10 / divisor);
            } catch (ArithmeticException ex) {
                System.out.println("Inner: arithmetic error");
            }
            int[] a = {1, 2};
            System.out.println(a[5]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Outer: index error");
        }
    }
}
