public class AbstractAndFinal {
    static abstract class Employee {
        final int id;
        Employee(int id) { this.id = id; }
        abstract int pay();
        final void printId() { System.out.println("ID: " + id); }
    }
    static final class Salaried extends Employee {
        Salaried(int id) { super(id); }
        @Override int pay() { return 30000; }
    }
    public static void main(String[] args) {
        Employee e = new Salaried(101);
        e.printId(); System.out.println("Pay: " + e.pay());
    }
}
