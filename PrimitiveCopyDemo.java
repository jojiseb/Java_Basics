
// Java Pass-by-Value Demo


public class PrimitiveCopyDemo {
    public static void main(String[] args) {
        int x = 10; //Box x holds bits for 10
        addFive(x); //java copies 10 from "x" into parameter "num"

        System.out.println(x); //10


        //If wanting to change value for caller

        int y = 30;

        y = addSix(y);

        System.out.println(y); //36
    }

    public static void addFive(int num) {
        num = num + 5;    //Changes only the "num" box (from 10 to 15)
        System.out.println(num); //prints 15
    }


    static int addSix(int num) {
        return num + 6;
    }
}