public class SuperKeyword {
    static class Employee {
        protected int basic;
        Employee(int basic) { this.basic = basic; }
        int salary() { return basic; }
    }
    static class Manager extends Employee {
        private int allowance;
        Manager(int basic, int allowance) {
            super(basic); this.allowance = allowance;
        }
        @Override int salary() { return super.salary() + allowance; }
        void show() {
            System.out.println("Base = " + super.salary());
            System.out.println("Total = " + salary());
        }
    }
    public static void main(String[] args) { new Manager(20000, 5000).show(); }
}
