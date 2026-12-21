public class InternDynamicDemo2 {
    public static void main(String[] args) {
        String dynamic1 = new String("Kerala");

        String dynamic2 = new String("Kerala");

        System.out.println(dynamic1 == dynamic2);

        String pooled1 = dynamic1.intern(); // No match found --> recorded in pool, returns pooled ref

        String pooled2 = dynamic2.intern(); // match found in pool --> returns same pooled ref

        System.out.println(pooled1 == pooled2);

        String dynamic3 = "World";

        String dynamic4 = new String("World");

        System.out.println(dynamic3 == dynamic4);

        String pooled3 = dynamic4.intern();

        System.out.println(pooled3 == dynamic3);

        String dynamic5 = new String("Bye");

        String pooled4 = dynamic5.intern();

        System.out.println(pooled4 == dynamic5);
    }
}
