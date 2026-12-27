package payroll;
public class Employee {
    private final int basic, allowance;
    public Employee(int basic, int allowance) {
        this.basic = basic; this.allowance = allowance;
    }
    public int grossPay() { return basic + allowance; }
}
