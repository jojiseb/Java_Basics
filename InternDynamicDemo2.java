public class InternDynamicDemo2 {
    public static void main(String[] args) {
        String dynamic1 = new String("Kerala");

        String dynamic2 = new String("Kerala");

        System.out.println(dynamic1 == dynamic2);

        String pooled1 = dynamic1.intern(); // No match found --> recorded in pool, returns pool ref

        String pooled2 = dynamic2.intern(); // match found in pool --> returns same pooled ref

        System.out.println(pooled1 == pooled2);
    }
}
