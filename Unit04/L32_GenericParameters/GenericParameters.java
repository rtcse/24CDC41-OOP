public class GenericParameters {
    interface Entry<K,V> {
        K key(); V value();
    }
    static class Pair<K,V> implements Entry<K,V> {
        final K k; final V v;
        Pair(K k,V v) { this.k=k; this.v=v; }
        public K key(){return k;}
        public V value(){return v;}
    }
    static class Numbers<T extends Number> {
        T a,b;
        Numbers(T a,T b){this.a=a;this.b=b;}
        double sum(){return a.doubleValue()+b.doubleValue();}
    }
    public static void main(String[] args){
        Entry<String,Integer> p=new Pair<>("Anu",85);
        System.out.println(p.key()+" -> "+p.value());
        System.out.println("Sum = "+new Numbers<>(3.5,4.0).sum());
    }
}
