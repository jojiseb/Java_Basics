package OOP.Introduction;

class Student1 {
    String name;
    int rollNo;
    float marks;



//Usage of this keyword is used to assign values to exact object which is being accessing or calling constructor
    //say Student1 st1 = new Student1(); , st1 's variable values will create as mentioned in constructor

    Student1() {
        this.name = "Arun";
        this.rollNo = 12;
        this.marks = 85.6f;
    }

    Student1(int rollNo, String name, float marks) {   // Constructor with no this keyword
        rollNo = rollNo;
        name = name;
        marks = marks;
    }

    Student1(Student1 stud) {
        this.rollNo = stud.rollNo;
        this.name = stud.name;
        this.marks = stud.marks;
    }

    void greeting() {
        System.out.println("\nHello , I am "+name);
    }

    void changeName(String newName) {
        name = newName;
    }
}

public class StudentEx2 {
    public static void main(String[] args) {
        Student1 student1 = new Student1(); //behind the scenes,
        // student1.name = "Arun",
        // student1.rollNo = 12,
        // student1.marks = 85.6f

        System.out.println("\nStudent1 Details : ");
        System.out.println(student1.name);
        System.out.println(student1.rollNo);
        System.out.println(student1.marks);

        Student1 student2 = new Student1();
        student2.greeting();
        student2.changeName("Varun");

        System.out.println(student2.name);


        Student1 stx = new Student1(2, "Xman", 74.5f);

        //When constructor with no this keyword assignment is called, 2 things happen:

        //1) Object allocation (Heap) - Java Creates Student1 object on heap with default values
        //2) Constructor Execution (Stack Frame) - Java pushes new stack frame onto current thread's call stack for Student1.
        //                                         Inside the frame lives the local parameter variables and hidden 'this' reference pointing to object

        // There is no instruction to write to heap object. Say when it encounters rollNo = rollNo, it has to decide which rollNo it refers to.
        // 2 candidates are parameter and field.

        //As per the scope, the parameter wins. So no writing is done to heap. This is called Shadowing.The parameter hides the field.

        //this.rollNo is the right way to say, not the one based on scope, instead on object

        System.out.println("\nStx Details : ");
        System.out.println(stx.name);
        System.out.println(stx.rollNo);
        System.out.println(stx.marks);


        student1.greeting();
        student2.greeting();

        stx.greeting();


        stx = new Student1(student2); //Constructor Overloading

        System.out.println("\nUpdated stx !");
        stx.greeting();

        System.out.println("\nStx Details : ");
        System.out.println(stx.name);
        System.out.println(stx.rollNo);
        System.out.println(stx.marks);
    }
}
