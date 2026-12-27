public class MultilevelHierarchy {
    static class Device {
        Device() { System.out.println("Device"); }
    }
    static class Computer extends Device {
        Computer() { System.out.println("Computer"); }
    }
    static class Laptop extends Computer {
        Laptop() { System.out.println("Laptop"); }
        void start() { System.out.println("Laptop starts"); }
    }
    public static void main(String[] args) { new Laptop().start(); }
}
