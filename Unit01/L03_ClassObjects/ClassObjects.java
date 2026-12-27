public class ClassObjects {
    static class Student {
        String name;
        int mark;
        void show() { System.out.println(name + ": " + mark); }
    }
    public static void main(String[] args) {
        Student a = new Student();
        a.name = "Anu"; a.mark = 80;
        Student b = a;  // same object, not a copy
        b.mark = 95;
        a.show();
        b.show();
        System.out.println(a == b);
    }
}
