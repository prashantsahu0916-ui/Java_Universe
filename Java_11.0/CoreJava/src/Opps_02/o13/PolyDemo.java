package Opps_02.o13;

// Mentor Analysis: Polymorphism demo: ek hi Parent reference pehle Parent, phir Child object ko point karta hai; static vs instance ka farak output me dikhta hai.

public class PolyDemo {
    public static void main(String[] args) {
        // Reference Parent ki, object bhi Parent ka
        Parent p;
        // reference Parent type ki, object bhi Parent ka
        p = new Parent();
        p.show();      // Parent ka show chalega  - static hai, reference se decide hota hai
        p.display();   // Parent ka display chalega kyuki parent's ref and parent's obj

        // Reference Parent ki, object Child ka - yehi polymorphism hai
        // upcasting: Child object Parent reference me rakha gaya
        p = new Child();
        p.show();      // Parent ka show hi chalega - static override nahi hota
        p.display();   // Child ka display chalega - object se decide hota hai
    }
}

/*
IMPORTANT CONCEPTS
- Expected output: Parent show, Parent display, Parent show (static hiding), Child display (overriding) - order yahi rahega.
- show() static hai isliye reference type (Parent) decide karta hai; display() instance hai isliye object type (Child) decide karta hai.
- Child class isi package ki alag file (Child.java) me hai; is file me sirf use ho raha hai.
- Edge case: p se Child ke sirf-child methods call nahi ho sakte bina downcasting ke; galat downcast ClassCastException dega.

INTERVIEW QUESTIONS AND ANSWERS
Q1. What is runtime polymorphism?
A1. Method call resolution at runtime based on the actual object, achieved through overriding and upcasting.
Q2. Why does p.show() still call Parent's method for a Child object?
A2. Because show() is static; static methods are hidden, not overridden, and bound by reference type.
Q3. What is upcasting and downcasting?
A3. Upcasting assigns a child object to a parent reference (implicit, safe); downcasting casts back to child (explicit, may throw ClassCastException).
Q4. Compile-time vs runtime polymorphism?
A4. Overloading is compile-time; overriding with dynamic dispatch is runtime.
Q5. What output does this program print?
A5. Parent show, Parent display, Parent show, then Child display.
*/
