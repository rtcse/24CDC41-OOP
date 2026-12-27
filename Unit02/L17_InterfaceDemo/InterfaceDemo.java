public class InterfaceDemo {
    interface Printable { void print(); }
    interface Exportable { void export(); }
    static class Report implements Printable, Exportable {
        public void print() { System.out.println("Printing report"); }
        public void export() { System.out.println("Exporting PDF (simulated)"); }
    }
    public static void main(String[] args) {
        Report r = new Report();
        Printable p = r; Exportable e = r;
        p.print(); e.export();
    }
}
