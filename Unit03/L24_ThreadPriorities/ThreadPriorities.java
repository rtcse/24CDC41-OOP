public class ThreadPriorities {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            Thread t = Thread.currentThread();
            System.out.println(t.getName() + " priority=" + t.getPriority());
        };
        Thread low = new Thread(task,"Low"), high = new Thread(task,"High");
        low.setPriority(Thread.MIN_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Before start: " + low.getState());
        low.start(); high.start();
        low.join(); high.join();
        System.out.println("After join: " + low.getState() + ", " + high.getState());
    }
}
