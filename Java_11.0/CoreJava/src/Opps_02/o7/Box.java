package Opps_02.o7;

// Mentor Analysis: Constructor overloading + this() chaining: Box() aur Box(side) dono master constructor Box(x,y,z) ko delegate karte hain.

public class Box {
    private int l, b, h;
    public Box() {
//        System.out.println("Box Constructor");
// constructor chaining: master constructor ko call, pehli line honi chahiye
//        this(0,0,0);     // ye error deta lekin jdk 25 ne kuchh chnage kiya hai baad me discus to abhi yahi mano ye error dega
        this(0,0,0);
        System.out.println("Bos Constructor");

    }
    public Box(int side) {
        // cube ke liye teeno side barabar bhej di
        this(side, side ,side);
    }

    // This is Master constructor
    // master constructor: asal assignment sirf yahi hota hai
    public Box(int x, int y, int z) {

        l = x;
        b = y;
        h = z;

    }
    public void showBox() {
        System.out.println(l + " " + b + " " + h);
    }
}
class UseBox{
    public static void main(String[] args) {
        Box box1 = new Box();
        Box box2 = new Box(2);
        Box box3 = new Box(1,2,3);
        box1.showBox();
        box2.showBox();
        box3.showBox();
    }
}

/*
IMPORTANT CONCEPTS
- Output: 'Bos Constructor' ek baar, phir 0 0 0 / 2 2 2 / 1 2 3. this(...) ke baad wala print isliye chal raha hai kyunki this() pehli statement hai.
- this() call constructor ki pehli statement honi chahiye (purane Java rule); comment me JDK 25 ke change ka zikr hai - flexible constructor bodies naye Java me aaya hai, par interview me classic rule hi batao.
- Master constructor pattern se assignment logic ek hi jagah rehta hai, duplication khatm hota hai. Har constructor O(1).
- Edge case: negative dimensions accept ho jayenge, koi validation nahi; volume/surface-area method bhi nahi hai, sirf showBox() hai.

INTERVIEW QUESTIONS AND ANSWERS
Q1. What is constructor overloading?
A1. Multiple constructors with different parameter lists in the same class.
Q2. What is constructor chaining with this()?
A2. One constructor calling another of the same class to reuse initialization logic.
Q3. Where must this() appear in a constructor?
A3. As the first statement, in classic Java rules.
Q4. Why use a master constructor?
A4. It centralizes assignment logic and avoids duplication across overloaded constructors.
Q5. Can this() and super() both be called in one constructor?
A5. No, only one of them, and it must be the first statement.
*/
