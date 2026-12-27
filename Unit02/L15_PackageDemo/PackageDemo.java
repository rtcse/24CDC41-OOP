import payroll.Employee;
public class PackageDemo {
    public static void main(String[] args) {
        Employee e = new Employee(20000, 5000);
        System.out.println("Gross pay = " + e.grossPay());
    }
}
