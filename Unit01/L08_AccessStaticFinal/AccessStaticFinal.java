public class AccessStaticFinal {
    static class Account {
        private int balance;
        private static int count;
        public static final int MINIMUM = 100;
        Account(int opening) {
            if (opening < MINIMUM) throw new IllegalArgumentException();
            balance = opening; count++;
        }
        public void deposit(int amount) {
            if (amount > 0) balance += amount;
        }
        public int getBalance() { return balance; }
        public static int getCount() { return count; }
    }
    public static void main(String[] args) {
        Account a1 = new Account(200), a2 = new Account(100);
        a1.deposit(50);
        System.out.printf("A1 balance=%d; accounts=%d; minimum=%d%n",
            a1.getBalance(), Account.getCount(), Account.MINIMUM);
    }
}
