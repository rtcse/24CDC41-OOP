public class GenericClass {
    static class Box<T> {
        private T value;
        Box(T value) { this.value = value; }
        T get() { return value; }
        void set(T value) { this.value = value; }
    }
    public static void main(String[] args) {
        Box<Integer> number = new Box<>(42);
        Box<String> word = new Box<>("Java");
        System.out.println("Integer: " + number.get());
        System.out.println("String: " + word.get());
    }
}
