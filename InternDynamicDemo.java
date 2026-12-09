public class InternDynamicDemo {
    public static void main(String[] args) {
        String a = new String("One"); //Separate heap object outside the pool
        String b = new String("One"); // Another separate heap object

        System.out.println(a == b);

        String c = "two";

        String d = c;

        System.out.println(c == d);

        String internedA = a.intern(); // no match found --> recorded in pool, returns pooled ref

        String internedB = b.intern(); // Match found in pool -> returns same pooled ref

        System.out.println(internedA == internedB);

        System.out.println(a == internedA);
    }
}
