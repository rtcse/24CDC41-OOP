public class RecursionDemo {
    static long factorial(int n) {
        if (n < 0 || n > 20) throw new IllegalArgumentException("Use 0..20");
        return n <= 1 ? 1 : n * factorial(n - 1);
    }
    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
    public static void main(String[] args) {
        System.out.println("factorial(5) = " + factorial(5));
        System.out.println("gcd(48,18) = " + gcd(48, 18));
    }
}
