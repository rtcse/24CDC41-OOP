public class StackQueueDemo {
    static class Stack {
        private final int[] a;
        private int size;
        Stack(int capacity) { a = new int[capacity]; }
        void push(int value) {
            if(size==a.length) throw new IllegalStateException("Stack full");
            a[size++]=value;
        }
        int pop() {
            if(size==0) throw new IllegalStateException("Stack empty");
            return a[--size];
        }
    }
    static class Queue {
        private final int[] a;
        private int front,size;
        Queue(int capacity) { a=new int[capacity]; }
        void enqueue(int v) {
            if(size==a.length) throw new IllegalStateException("Queue full");
            a[(front+size)%a.length]=v; size++;
        }
        int dequeue() {
            if(size==0) throw new IllegalStateException("Queue empty");
            int v=a[front];front=(front+1)%a.length;size--;return v;
        }
    }
    public static void main(String[] args) {
        Stack s=new Stack(3);s.push(10);s.push(20);
        System.out.println("Stack pop: "+s.pop());
        Queue q=new Queue(3);q.enqueue(10);q.enqueue(20);
        System.out.println("Queue dequeue: "+q.dequeue());
    }
}
