package Opps_02.o4;
class Student {

    public static int x =10;

    public Student() {
        System.out.println("called constructor...");
    }
    static {
        System.out.println("static block called...");
        // sabse pahle always static block call hota hai thann others or sirf ek bar run hota hai ye r
    }
}

public class UseStudent {
    public static void main(String[] args) {
        System.out.println(Student.x);
        System.out.println("PYTHON full STack se EVM Hack ho jata hai....");
        Student student = new Student();
        Student student1 = new Student();
        Student student2 = new Student();
    }

}
