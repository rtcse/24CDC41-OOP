public class StringBasics {
    public static void main(String[] args) {
        String a = "Java";
        String b = new String("Java");
        String extended = a.concat(" Programming");
        System.out.println("Original: " + a);
        System.out.println("Changed: " + extended);
        System.out.println("Equal values: " + a.equals(b));
        System.out.println("Same reference: " + (a == b));
    }
}
