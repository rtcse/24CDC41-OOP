public class VarargsAndGC {
    static int sum(int... values) {
        int result = 0;
        for (int n : values) result += n;
        return result;
    }
    public static void main(String[] args) {
        int[] values = new int[args.length];
        for (int i = 0; i < args.length; i++) values[i] = Integer.parseInt(args[i]);
        System.out.println("Sum = " + sum(values));
        Object a = new Object();
        Object b = a;
        a = null;
        b = null; // object is now unreachable from these references
        System.gc(); // request only: not a promise of immediate collection
        System.out.println("Object may be eligible for collection.");
    }
}
