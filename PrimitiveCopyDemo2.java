public class PrimitiveCopyDemo2 {
    public static void main(String[] args) {
        int val = 30;

        multiplyBy10(val); //copy of val is handed to param value.
        // So, New box "value" created in stack frame with 30 as value

        System.out.println("Inside main() after multiplying : "+val); // Original stays the same


        //If needed to change original value:

        int check = 40;

        check = multiplyBy20(check);

        System.out.println("Inside main() after multiplying : "+check);
    }

    static void multiplyBy10(int value) {
        value = value * 10;  // Change is made to copy inside the stackFrame
        System.out.println("Inside multiplyBy10() : "+value);
    }

    static int multiplyBy20(int param) {
        param = param * 20;
        System.out.println("Inside multiplyBy20() : "+param);
        return param;
    }
}
