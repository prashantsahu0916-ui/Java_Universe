package Opps_02.o5;

// Mentor Analysis: Newer-Java style instance main(): bina public/static/String[] ke entry point - sirf naye JDK me chalega.

//public class Modernjava {
//    public static void main(String[] args) {
//        System.out.println(this); Error
//    }
//}
public class Modernjava {
    // instance main: object banta hai, isliye 'this' available hai
    void main()
    {

        System.out.println("Hello World");
        // this chalega kyunki ye instance method hai, static nahi
        System.out.println(this);   //okay
    }
}

/*
IMPORTANT CONCEPTS
- Traditional entry point public static void main(String[] args) hai - purane/sab JDK versions me yahi chalta hai, interview me yahi jawab do.
- Instance main() newer Java (Java 21 preview se shuru, baad me compact source files / JEP 512 direction) ka feature hai; purane JDK par ye program 'main method not found' error dega. Apna JDK version check karke hi chalao.
- Static main me 'this' error deta hai kyunki koi object nahi hota (upar commented code yahi dikhata hai); instance main me JVM pehle object banata hai isliye this chal jata hai.
- Edge case: command-line arguments yahan mil hi nahi sakte kyunki parameter hi nahi hai; args chahiye to traditional signature use karo.

INTERVIEW QUESTIONS AND ANSWERS
Q1. What is the traditional main method signature?
A1. public static void main(String[] args).
Q2. Why is main static traditionally?
A2. So the JVM can call it without creating an object first.
Q3. Why does 'this' fail in static main but work here?
A3. Static methods have no current object; this instance main runs on an object created by the JVM in newer Java.
Q4. Will void main() run on older JDKs?
A4. No, it is a newer-Java feature; older JDKs require the traditional signature.
Q5. How do you receive command-line arguments?
A5. Through the String[] args parameter of the traditional main method.
*/
