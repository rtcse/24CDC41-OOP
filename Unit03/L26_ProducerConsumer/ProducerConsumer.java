public class ProducerConsumer {
    static class Slot {
        private int value;
        private boolean full;
        synchronized void put(int n) throws InterruptedException {
            while (full) wait();
            value = n; full = true;
            System.out.println("Produced " + n);
            notifyAll();
        }
        synchronized int take() throws InterruptedException {
            while (!full) wait();
            int n = value; full = false;
            System.out.println("Consumed " + n);
            notifyAll();
            return n;
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Slot slot = new Slot();
        Thread producer = new Thread(() -> {
            try { for (int i=1; i<=3; i++) slot.put(i); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread consumer = new Thread(() -> {
            try { for (int i=1; i<=3; i++) slot.take(); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        producer.start(); consumer.start(); producer.join(); consumer.join();
    }
}
