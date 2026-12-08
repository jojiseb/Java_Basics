package OOP.Introduction;

import java.util.Arrays;

class Student {
    int rollNo;
    String name;
    float marks;
}

public class StudentEx1 {
    public static void main(String[] args) {
//        Student student1;       Declared with no initialization
//        System.out.println(student1);

        Student[] students = new Student[5];
        System.out.println(Arrays.toString(students)); //Since nothing is initialized, default values will be null


        Student student1;
        student1 = new Student(); // new keyword dynamically allocates memory at runtime and returns a reference to it
                                    // which will be stored in reference variable

        //Object will be created in Heap memory , reference variable will point to this

        //Dynamic memory allocation means memory is allocated when the program is running

        System.out.println("\nRoll No: "+student1.rollNo+", Student name : "+student1.name+", marks : "+student1.marks); //Default values when no other
                                                                                                        // values are initialized in Object student1


        //Now Say another object is instantiated with values

        Student student2 = new Student();
        student2.name = "rakesh";
        student2.rollNo = 40;
        student2.marks = 75;

        //Initialised values will be shown as they are assigned in Object student2
        System.out.println("\nRoll No: "+student2.rollNo+", Student name : "+student2.name+", marks : "+student2.marks);


    }
}
