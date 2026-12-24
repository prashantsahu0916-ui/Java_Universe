package Opps_02.o4;

// Mentor Analysis: Static block vs constructor order demo: static block class load par ek baar, constructor har object par.
class Student {

    // static variable: class load hote hi banta hai, ek hi copy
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
        // x access karte hi class load hogi, static block chalega
        System.out.println(Student.x);
        System.out.println("PYTHON full STack se EVM Hack ho jata hai....");
        // pehla object: constructor chalega, static block dobara nahi
        Student student = new Student();
        Student student1 = new Student();
        Student student2 = new Student();
    }

}

/*
IMPORTANT CONCEPTS
- Output order: 'static block called...', phir 10, phir PYTHON wali line, phir teen baar 'called constructor...'.
- Static block sirf ek baar, class loading/initialization par chalta hai - pehle object se pehle, Student.x access karte hi trigger ho jata hai.
- Constructor har new par chalta hai (3 objects = 3 baar), static block dobara nahi chalta chahe kitne bhi object banao.
- Edge case: sirf Student.x padhne se bhi class initialize ho jati hai; static final compile-time constant padhne se initialization trigger nahi hoti (special case).

INTERVIEW QUESTIONS AND ANSWERS
Q1. When does a static block run?
A1. Once, when the class is first initialized, before any object is created or static member is used.
Q2. How many times does the constructor run here?
A2. Three times, once per new Student() object.
Q3. What is the output order?
A3. Static block message, then 10, then the PYTHON line, then three constructor messages.
Q4. Static block vs constructor?
A4. Static block initializes class-level state once; constructor initializes each object's state.
Q5. Can a class have multiple static blocks?
A5. Yes, they run in the order they appear in the source.
*/
