package Opps_02.o13;

// Mentor Analysis: Static vs instance method ka base class: show() static (hiding), display() instance (overriding) ke liye taiyaar.

public class Parent {
    // static method - class se judta hai, object se nahi
    // static: class se call hota hai, object ki zaroorat nahi
    public static void show() {
        System.out.println("In Show of Parent");
    }

    // instance method - object ke hisaab se chalega, override hoga
    // instance: object par call hota hai, child override kar sakta hai
    public void display() {
        System.out.println("In Display of Parent");
    }
}

/*
IMPORTANT CONCEPTS
- Static method class se juda hota hai; child me same signature ho to wo overriding nahi, method hiding hota hai - reference type decide karta hai.
- Instance method override hota hai; runtime par object type decide karta hai (dynamic dispatch).
- Static method instance variable/method ko directly access nahi kar sakta kyunki uske paas 'this' nahi hota.
- Edge case: Parent p = new Child(); p.show() phir bhi Parent ka chalega - yehi PolyDemo me dikhaya gaya hai.

INTERVIEW QUESTIONS AND ANSWERS
Q1. What is method hiding?
A1. When a subclass defines a static method with the same signature as the parent, it hides rather than overrides it.
Q2. Can static methods be overridden?
A2. No. They are resolved at compile time by reference type, not at runtime by object type.
Q3. Can a static method access instance variables?
A3. Not directly; it needs an object reference because there is no 'this'.
Q4. Why call static methods via class name?
A4. It makes clear the method belongs to the class; calling via object is legal but misleading.
*/
