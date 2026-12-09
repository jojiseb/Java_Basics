package OOP.CustomClass;

class CounterEx {
    int value;

    CounterEx(int val) {
        this.value = val;
    }
}

public class CustomObjectDemo2 {
    public static void main(String[] args) {
        CounterEx ex1 = new CounterEx(120);

        System.out.println(ex1.value);

        modifyValue(ex1);

        System.out.println("main(): After changing using modifyValue() : "+ex1.value);


        CounterEx ex2 = new CounterEx(9);

        modifyValueTest(ex2);

        System.out.println("main(): After changing using modifyValueTest() : "+ex2.value);


        CounterEx ex3 = new CounterEx(300);

        ex3 = changedValue(ex3);

        System.out.println("main(): After changing using changedValue() : "+ex3.value);

    }

    static void modifyValue(CounterEx c1) {
        System.out.println("Inside method , before changing : "+c1.value);
        c1.value = 131;

        System.out.println("Inside method, after changing : "+c1.value);
    }

    static void modifyValueTest(CounterEx c2) {
        System.out.println("Inside method , before changing : "+c2.value);
        c2 = new CounterEx(90);   //c2's local copy gets changed to new object in heap CounterEx(90)
                                    //ex2 still points to same old object in heap

        System.out.println("Inside method, after changing : "+c2.value);
    }

    static CounterEx changedValue(CounterEx c3) {
        System.out.println("Inside method , before changing : "+c3.value);
        return new CounterEx(3000);
    }
}
