public class StringMemory {
    public static void main(String[] args) {
        String a = new String("Hello"); //2 objects gets created -  1 in SCP (Since literal "Hello" is not present in SCP) and other in heap
                                            // Object in SCP remains unreferenced, heap object is referenced by a

        String b = "Hello"; // No objects gets created as String literal ("Hello") already exists in SCP (Created by above statement)
                            // So, b just points to object in SCP

        System.out.println(a == b); // false - reference comparison. Here b points to object in SCP and a still points to object inside heap, but outside SCP

        System.out.println(a.equals(b)); // equals() performs a content-based comparison, checking characters one-by-one.
        // It doesn't compare memory addresses or object identity
        // equals() returns true when 2 Strings contains same characters in same order, regardless of where they
        // are stored in memory

        // a.equals(b)

        // Java takes Object referenced by a. Read its internal char array (value[] field)
        // Takes the SCP object referenced by b. Read its internal char array
        // Compare both array character-by-character
        // Returns true as both contain "Hello"


        String x = "Good" + "Bye"; // Compile time concatenation when all operands are literals

            // Compiler rewrites in to String x = "GoodBye";
            //Only one String literal gets created in SCP : "GoodBye"
        //No intermediate "Good" + "Bye" objects exist in run-time

        //Run-time concatenation when one of operands are not literal

        String g = "See";
        String h = g + "You";

        System.out.println("Testing out run-time concat and interning facts: ");

        System.out.println(h.intern() == "SeeYou");


        System.out.println("Pointing s to h : ");
        String s = h;

        System.out.println(s == "SeeYou");


        System.out.println();
        String j = "Joy";
        String k = new String("Joy");

        System.out.println(j == k);

        String l = k;

        System.out.println(l == j);

        String m = k.intern();

        System.out.println(m == j);

        System.out.println("m's hashcode : "+m.hashCode()+", and j's hashCode : "+j.hashCode());

    }
}
