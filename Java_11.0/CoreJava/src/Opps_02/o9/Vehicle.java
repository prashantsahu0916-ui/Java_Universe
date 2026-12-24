package Opps_02.o9;

// Mentor Analysis: Constructor chaining in inheritance: Car banate hi pehle parent Vehicle ka constructor, phir Car ka chalta hai (implicit super()).

public class Vehicle {
    // parent constructor: sabse pehle yahi chalega
    public Vehicle() {
        System.out.println("Vehicle parent constructor called");
    }
}

class Car  extends Vehicle {
    // child constructor: pehli line me chhupa hua super(); hai
    public Car() {
        System.out.println("Car child constructor called");
    }
}
class UseCar{
    public static void main(String[] args) {
        // ek hi new, par do constructor print honge
        Car car = new Car();
    }
}

/*
IMPORTANT CONCEPTS
- Output order: 'Vehicle parent constructor called' phir 'Car child constructor called' - parent hamesha pehle initialize hota hai.
- Child constructor ki pehli line me compiler khud super(); jod deta hai agar tum na likho; parent me sirf parameterized constructor ho to super(args) khud likhna padega, warna compile error.
- Constructor inherit nahi hote aur override bhi nahi hote; har class ka apna constructor chain se chalta hai.
- Edge case: teen level ki hierarchy ho to sabse upar wala parent pehle, phir beech wala, phir child - order hamesha top-down rehta hai.

INTERVIEW QUESTIONS AND ANSWERS
Q1. In what order do constructors run in inheritance?
A1. Parent first, then child, top-down through the hierarchy.
Q2. What is implicit super()?
A2. The compiler inserts a no-argument super() call as the first line of a child constructor if none is written.
Q3. When must you write super(args) explicitly?
A3. When the parent has no no-argument constructor.
Q4. Are constructors inherited or overridden?
A4. Neither; each class has its own constructors, chained via super().
Q5. Can this() and super() appear together?
A5. No, a constructor can start with only one of them.
*/
