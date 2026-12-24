package Opps_02.o13;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye static method hiding vs instance method overriding ka farq dikhata hai (Parent class isi package me alag file me hai).
 */

// Child, Parent ko extend karta hai - Parent ki saari cheezein milegi
public class Child extends Parent {
    // static method dobara likha - ye override nahi, method hiding hai
    public static void show() { // static hai, isliye hiding - reference type decide karega
        System.out.println("In Show of Child");
    }

    // display() ko override kiya - Child wala chalega, Parent wala nahi
    public void display() { // instance hai, isliye overriding - object type decide karega
        System.out.println("In Display of Child");
    }
}

/*
IMPORTANT CONCEPTS:
- Static method override nahi hota, hide hota hai: Parent ref se Child object par bhi Parent.show() chalega; Child ref se Child.show().
- Instance display() sach me override hota hai: reference chahe Parent ka ho, object Child ka hai to Child.display() chalega (dynamic dispatch).
- Static method ko object se call karna allowed hai lekin buri practice hai; class naam se call karo.
- Parent class is file me nahi hai; agar Parent me show() static aur display() instance na ho to compile error aayega - dependency note karo.
- @Override static method par nahi lag sakta.
- Complexity O(1).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is method hiding?
A1. When a child class defines a static method with the same signature as the parent's static method, it hides it instead of overriding it.
Q2. Which show() runs if a Parent reference points to a Child object?
A2. The parent's show() runs because static methods are bound by the reference type at compile time.
Q3. Which display() runs in the same situation?
A3. The child's display() runs because instance methods use dynamic dispatch based on the object type.
Q4. Can we put @Override on a static method?
A4. No, because static methods are hidden, not overridden, so the annotation causes a compile error.
Q5. How should static methods be called?
A5. Through the class name, like Child.show(), not through an object reference.
*/
