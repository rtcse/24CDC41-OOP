package core;
public class SamePackage {
    public static void show() {
        Base b = new Base();
        System.out.printf("Same package: %d,%d,%d%n", b.pub,b.prot,b.pkg);
        // b.secret is inaccessible here.
    }
}
