public class StringBufferDemo {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Java");
        System.out.println("Start: " + sb);
        sb.append(" OOP");
        sb.insert(0, "Learn ");
        sb.delete(0, 6);
        System.out.println("Edited: " + sb);
        System.out.println("Reversed: " + sb.reverse());
    }
}
