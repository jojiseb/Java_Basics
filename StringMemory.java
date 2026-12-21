public class StringMemory {
    public static void main(String[] args) {
        String a = new String("Hello"); //2 objects gets created -  1 in SCP and other in heap
                                            // Object in SCP remains unreferenced, heap object is referenced by a

        String b = "Hello"; // No objects gets created as String literal ("Hello") already exists in SCP
                            // So, b just points to object in SCP

        System.out.println(a == b);

        System.out.println(a.equals(b)); // equals() performs a content-based comparison, checking characters one-by-one.
        // It doesn't compare memory addresses or object identity
        // equals() returns true when 2 Strings contains same characters in same order, regardless of where they
        // are stored in memory

        // a.equals(b)

        // Java takes Object referenced by a. Read its internal char array (value[] field)
        // Takes the SCP object referenced by b. Read its internal char array
        // Compare both array character-by-character
        // Returns true as both contain "Hello"


    }
}
