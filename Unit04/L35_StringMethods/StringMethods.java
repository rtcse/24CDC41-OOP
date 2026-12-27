public class StringMethods {
    public static void main(String[] args) {
        String record = "  Anu,85  ".trim();
        String[] fields = record.split(",");
        System.out.println("Name: " + fields[0].toUpperCase(java.util.Locale.ROOT));
        System.out.println("Mark: " + Integer.parseInt(fields[1]));
        System.out.println("Length: " + record.length());
        System.out.println("Prefix: " + record.substring(0, 3));
        System.out.println("Position: " + record.indexOf("Anu"));
        System.out.println("Cleaned: " + record.replace(',', '-'));
    }
}
