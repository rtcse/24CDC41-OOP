public class ConstructorsThis {
    static class Product {
        private String name;
        private double price;
        Product() { this("Pen", 10); }
        Product(String name, double price) {
            this.name = name; this.price = price;
        }
        void show() { System.out.println(name + ": " + price); }
    }
    public static void main(String[] args) {
        new Product("Notebook", 40).show();
        new Product().show();
    }
}
