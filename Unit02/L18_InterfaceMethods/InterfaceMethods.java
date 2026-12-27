public class InterfaceMethods {
    interface Loggable {
        default void log(String message) { System.out.println(format(message)); }
        private String format(String message) { return "LOG: " + message; }
        static boolean valid(String s) { return s != null && !s.isBlank(); }
    }
    static class Service implements Loggable { }
    public static void main(String[] args) {
        Service s = new Service();
        s.log("saved");
        System.out.println("valid = " + Loggable.valid("saved"));
    }
}
