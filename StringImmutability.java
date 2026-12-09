
//String Objects in java are immutable - Once a String object is created on heap, its internal characters
// cannot be changed. There is no way to mutate an existing String in place.


public class StringImmutability {
    public static void main(String[] args) {
        String greeting = "Hello"; //Box "greeting" -> reference to "Hello" on heap
        changeGreeting(greeting); // Copies the reference to parameter "msg"

        System.out.println("main() : "+greeting); //Still "Hello"
    }

    static void changeGreeting(String msg) {
        msg = "Good Bye";         // Creates a new String "Good Bye" and points local "msg" to it
        System.out.println("changeGreeting() : "+msg); // Prints "Good Bye"
    }
}
