public class CustomException {
    static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String msg) { super(msg); }
    }
    static class Wallet {
        int balance = 500;
        void withdraw(int amount) throws InsufficientBalanceException {
            if (amount <= 0) throw new IllegalArgumentException("Positive amount required");
            if (amount > balance) throw new InsufficientBalanceException("insufficient balance");
            balance -= amount;
        }
    }
    public static void main(String[] args) {
        Wallet wallet = new Wallet();
        try { wallet.withdraw(800); }
        catch (InsufficientBalanceException ex) {
            System.out.println("Rejected: " + ex.getMessage());
        }
        System.out.println("Balance=" + wallet.balance);
    }
}
