package OOP.Abstraction;

abstract class BaseEx {
    final void display() {
        System.out.println("Final Method in Abstract Base");
    }

    static void show() {
        System.out.println("Static method");
    }
}

class DerivedEx extends BaseEx {

}

public class WithFinalAndStaticMethods {
    public static void main(String[] args) {
        DerivedEx obj = new DerivedEx();
        obj.display();
        BaseEx.show();
    }
}
