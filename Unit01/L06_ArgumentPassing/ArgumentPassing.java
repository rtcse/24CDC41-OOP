public class ArgumentPassing {
    static class Point {
        int x;
        Point(int x) { this.x = x; }
    }
    static void change(int n, Point p) {
        n = 99;     // changes only local copy
        p.x = 7;    // mutates the referenced object
        p = new Point(100); // local reference reassignment
    }
    static Point shifted(Point p, int d) { return new Point(p.x + d); }
    public static void main(String[] args) {
        int n = 10;
        Point p = new Point(3);
        change(n, p);
        Point q = shifted(p, 3);
        System.out.printf("n=%d, p.x=%d, q.x=%d%n", n, p.x, q.x);
    }
}
