public class GenericMethods {
    static <T extends Comparable<? super T>> T max(T a,T b){
        return a.compareTo(b) >= 0 ? a : b;
    }
    public static void main(String[] args){
        System.out.println("Maximum number="+max(4,9));
        System.out.println("Maximum word="+max("Apple","Zoo"));
    }
}
