import core.Base;
import core.SamePackage;
import client.Subclass;
public class PackageAccess {
    public static void main(String[] args) {
        SamePackage.show();
        new Subclass().show();
        System.out.println("Outsider: " + new Base().pub);
    }
}
