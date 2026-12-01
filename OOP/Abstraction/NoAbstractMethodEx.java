package OOP.Abstraction;

abstract class Base {
    void display() {
        System.out.println("Base class Method");
    }
}

class Derived extends Base {

}

public class NoAbstractMethodEx {
    public static void main(String[] args) {
//        Base base = new Base();

        Derived obj = new Derived();
        obj.display();
    }
}
