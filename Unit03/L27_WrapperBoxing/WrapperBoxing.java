public class WrapperBoxing {
    public static void main(String[] args) {
        Integer a = 10, b = 20; // autoboxing
        int sum = a + b; // unboxing
        System.out.println(sum);
        System.out.println("Parsed = " + Integer.parseInt("42"));
        Integer x = Integer.valueOf(1000), y = Integer.valueOf(1000);
        System.out.println("Equal = " + x.equals(y)); // compare values
        Integer missing = null;
        if (missing != null) System.out.println(missing.intValue());
    }
}
