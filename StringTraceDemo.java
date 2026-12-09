public class StringTraceDemo {
    public static void main(String[] args) {
        String s = "Hi";  // String pool - "Hi"
        mutateOrReassign(s); // passes copy of s's reference to param

        String st = appendWorld(s); // captures returned reference

        System.out.println(st); //Prints "Hi World"
    }

    static void mutateOrReassign(String param) {
        //Now, Both 'param' and 's' points to "Hi"

        param.concat("!"); // creates "Hi!" on heap, not stored anywhere as return value is not taken
        param = "Bye"; // Points local 'param' to "Bye" - Pool; 's' still points to "Hi"
    }

    static String appendWorld(String param) {
        return param + " World"; // Creates new String "Hi World" on heap and return its reference
    }


}
