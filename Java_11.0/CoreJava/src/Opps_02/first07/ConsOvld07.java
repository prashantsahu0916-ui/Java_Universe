package Opps_02.first07;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye constructor overloading dikhata hai: default, cube (1 arg), cuboid (3 args) aur copy constructor.
 */

public class ConsOvld07 {
    private int l, b, h; // dimensions, bahar se direct access nahi
    public ConsOvld07() {
        l =b =h= 0;
    }
    public ConsOvld07(int side) {
        l = b= h = side;

    }
    public ConsOvld07(int length, int breadth, int hight) {
        l = length;
        b = breadth;
        h = hight;

    }
    //copy constructor
    public ConsOvld07( ConsOvld07 P) { // copy constructor: dusre object se values copy
        l = P.l;
        b = P.b;
        h = P.h;
    }
    public void show() {
        System.out.println("length = " + l + ", breadth = " + b + ", hight = " + h);

    }
}

/*
IMPORTANT CONCEPTS:
- Constructor overloading: same class name, alag parameters; object banate time sahi constructor chuna jata hai.
- Default constructor yahan explicitly likha hai; ek bhi constructor likhne par Java default constructor nahi deta.
- Copy constructor Java me built-in nahi hai, hum khud likhte hain; ye naya object banakar values copy karta hai (yahan primitive fields, isliye deep copy jaisa effect).
- Agar fields reference type hote to sirf reference copy hota (shallow copy) - dhyan rakhna.
- Validation nahi hai: negative side/length accept ho jayegi - real code me check lagana chahiye.
- this() se ek constructor dusre ko call karke duplication kam kar sakte hain.
- Complexity O(1) per constructor.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is constructor overloading?
A1. It means a class has multiple constructors with different parameter lists so objects can be created in different ways.
Q2. Does Java provide a copy constructor?
A2. No, Java does not provide one automatically; we write it manually by taking an object of the same class as a parameter.
Q3. What happens to the default constructor when we write any constructor?
A3. Java stops providing the no-argument constructor, so we must write it ourselves if we need it.
Q4. What is the difference between shallow and deep copy?
A4. Shallow copy copies references, so both objects share nested objects; deep copy creates independent copies of nested objects too.
Q5. Can a constructor call another constructor?
A5. Yes, using this() as the first statement, which is called constructor chaining.
*/
