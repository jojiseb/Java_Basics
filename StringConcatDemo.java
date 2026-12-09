public class StringConcatDemo {
    public static void main(String[] args) {
        String word = "java";

        tryAppend(word);

        System.out.println(word); //Still "java"

        word = word.concat(" spring boot"); //Must capture the returned new String

        System.out.println(word); // Now "java spring boot"

        String y = "young";

        y.concat("&free"); // returned String is not captured

        System.out.println(y);
    }

    static void tryAppend(String s) {
        s.concat(s);
    }
}
