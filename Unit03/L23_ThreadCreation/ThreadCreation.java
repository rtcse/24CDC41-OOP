public class ThreadCreation {
    static class Worker extends Thread {
        Worker(String name) { super(name); }
        public void run() {
            for (int i=1; i<=3; i++) System.out.println(getName() + ": " + i);
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Thread a = new Worker("A");
        Thread b = new Thread(() -> {
            for (int i=1; i<=3; i++)
                System.out.println(Thread.currentThread().getName() + ": " + i);
        }, "B");
        a.start(); b.start();
        a.join(); b.join();
        System.out.println("Done");
    }
}
