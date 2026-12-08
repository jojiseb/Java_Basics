package OOP.CustomClass;

//Demo of why Java is pass-by-value and not pass-by-reference

class Counter {
    int count;

    Counter(int count) {
        this.count = count;
    }
}

public class CustomObjectDemo {
    public static void main(String[] args) {
        Counter c = new Counter(100); //Stack frame "main": box "c" points to Counter(100) on heap
        modify(c);                  // Java copies the reference in "c" into parameter ref

        System.out.println(c.count);


        Counter test = new Counter(30);
        System.out.println("before edit test count in main(): "+test.count);
        newModify(test);

        System.out.println("After edit test count in main(): "+test.count);

        //If wanting to change value for caller

        Counter b = new Counter(90);

        b = changedValue(b);

        System.out.println("Changed value test: "+b.count);
    }

    static void modify(Counter ref) {
        ref.count = 200;  //follows "ref" to heap object and change its value
    }

    static void newModify(Counter ref) {
        ref = new Counter(80); //puts a new reference into box "ref"
        System.out.println("Inside newModify() after putting a new reference : "+ref.count);
    }

    static Counter changedValue(Counter ref) {
        ref = new Counter(20000);
        return ref;
    }
}
