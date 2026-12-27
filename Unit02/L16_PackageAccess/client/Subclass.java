package client;
import core.Base;
public class Subclass extends Base {
    public void show() {
        System.out.printf("Subclass: %d,%d%n", pub, prot);
        // System.out.println(pkg); // package-private: inaccessible
    }
}
