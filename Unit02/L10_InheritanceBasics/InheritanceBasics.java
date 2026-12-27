public class InheritanceBasics {
    static class Person {
        protected String name;
        Person(String name) { this.name = name; }
        void introduce() { System.out.println("Name: " + name); }
    }
    static class Student extends Person {
        private int roll;
        Student(String name, int roll) { super(name); this.roll = roll; }
        void showRoll() { System.out.println("Roll number: " + roll); }
    }
    public static void main(String[] args) {
        Student s = new Student("Anu", 101);
        s.introduce(); s.showRoll();
    }
}
