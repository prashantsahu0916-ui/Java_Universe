package Opps_02.o10;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye constructor chaining dikhata hai: this() se ek constructor dusra, aur super() se parent constructor call hota hai.
 */

public class Vehicle {
    public Vehicle(int x) {
        this((double)x); // pehle double wala constructor chalega
        System.out.println("Vehicle Para Constructor called :" + x);

    }
    public Vehicle(double y) {
        System.out.println("Vehicle para double Constructor called :" + y);
    }

}

class Car  extends Vehicle {
    public Car() {
        super(100); // parent Vehicle(int) chalega, fir Car ka body
        System.out.println("Car Constructor called");
    }
}
class UseCar{
    public static void main(String[] args) {
        Car car = new Car();
    }
}

/*
IMPORTANT CONCEPTS:
- Output order: Vehicle para double Constructor called :100.0 -> Vehicle Para Constructor called :100 -> Car Constructor called.
- this() aur super() dono constructor ki pehli statement honi chahiye; ek constructor me dono ek saath nahi aa sakte.
- Parent class me default (no-arg) constructor nahi hai, isliye Car ko super(100) explicitly likhna pada; na likhte to compile error aata.
- Constructor inheritance nahi hota; child apna constructor banata hai aur super se parent ko bulata hai.
- (double)x cast ki wajah se double wala overload chuna gaya.
- Complexity O(1).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is constructor chaining?
A1. It is calling one constructor from another using this() within the class or super() for the parent class.
Q2. What is the output order here?
A2. First the double constructor of Vehicle, then the int constructor of Vehicle, then the Car constructor.
Q3. Why must Car call super(100) explicitly?
A3. Because Vehicle has no no-argument constructor, so the compiler cannot insert a default super() call.
Q4. Can this() and super() both appear in one constructor?
A4. No, both must be the first statement, so only one of them can be used.
Q5. Are constructors inherited?
A5. No, constructors are not inherited; the child defines its own and calls the parent's through super().
*/
