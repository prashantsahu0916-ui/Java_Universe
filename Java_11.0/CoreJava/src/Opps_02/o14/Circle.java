package Opps_02.o14;

// Mentor Analysis: final keyword demo: PI final (par static nahi - memory waste), constant blank final jo constructor me ek baar set hota hai.

public class Circle {
    private double radius; // normal variable - har object ki alag value, badli ja sakti hai

    // PI har circle ke liye same hai (3.14), phir bhi final hai, static nahi.
    // Isliye har object ki apni alag copy banegi - memory waste hai.
    // Sahi tareeka: static final double PI = 3.14; - ek hi copy, sab share karenge.
    // final: value lock; static hota to ek hi shared copy banti
    private final double PI = 3.14;

    // Blank final variable - declaration par value nahi di, isliye
    // constructor mein ek hi baar value deni hi padegi, nahi to compile error.
    // Ye har object ke liye alag ho sakti hai, isliye ye static nahi hai.
    // kyuki static ki ek hi copy banti hai
    private final double constant;

    public Circle(double radius, double constant) {
        // constant ko pehli aur aakhri baar yahin value milti hai.
        // Iske baad dobara assign karna mana hai - final rule.
        // blank final ki pehli aur aakhri assignment yahi hai
        this.constant = constant;
        this.radius = radius;
        System.out.println(constant);
        System.out.println(radius);
        System.out.println(PI);
    }
}

class UseCircle {
    public static void main(String[] args) {
        // radius=56, constant=1.0 ke saath object bana
        Circle circle = new Circle(56, 1.0);
        // PI aur constant ki value ab kabhi change nahi hogi - final hai.
        // circle.PI = 3.15; // Error - final ko dobara assign nahi kar sakte
        // iss object ke liye aab constant change hai ho sakta but dusre object ke liye constant ke
        // ki value alag ho sakti hai isliye bo static nahi ho sakta kyuki uski ek hi copy banti hai
    }
}

// ===== Important Concept - Short Notes =====
// 1. final = ek hi baar value, dobara change nahi.
//    Normal final ko declaration par ya constructor mein value do.
//
// 2. Blank final = final likha, value nahi di.
//    Isko constructor mein value deni hi padegi, warna compile error.
//    Example: constant - har object ke liye alag value ho sakti hai.
//
// 3. static final = class-level constant, ek hi copy sab objects ke liye.
//    Value sab ke liye same ho to static banao, warna har object
//    apni copy banayega aur memory waste hogi.
//    Example: PI = 3.14 har circle ke liye same hai, isliye static final.
//
// 4. static final ko constructor mein initialise NAHI kar sakte.
//    Constructor har object par chalta hai, static ek hi baar banta hai.
//    Isliye static final ko declaration par ya static block mein value do.
//    Example: static final double PI = 3.14;
//
// 5. UPPERCASE kyun?
//    static final constant ko UPPER_SNAKE_CASE mein likhte hain, jaise PI, MAX_VALUE.
//    Isse padhte hi pata chal jata hai ye constant hai, normal variable nahi.
//    Ye Java ki convention hai, rule nahi, lekin har jagah follow hoti hai.
//
// 6. Kaunsa final static bane, kaunsa nahi?
//    PI -> static final, kyunki value sab ke liye same hai.
//    constant -> sirf final (instance), kyunki har object ki value alag ho sakti hai.
//    Agar constant ko static bana diya, to saare circles ki ek hi value ho jayegi.
// Timing Mismatch - Summary Comment Notes
// ========================================
// Sawal: static final ko constructor mein value kyun nahi de sakte?
// Jawab: Timing mismatch hai - class load hone ka time
//        aur object banne ka time alag hai.
//
// Timeline:
// Step 1 - Class load hoti hai.
//          JVM pehli baar class ko load karta hai.
//          Usi waqt static variables memory mein bante hain.
//          static final ki value usi waqt lock honi chahiye.
//
// Step 2 - Object banta hai.
//          Jab new likhte ho, tab constructor chalta hai.
//          Ye class load hone ke bahut baad hota hai.
//          Agar static final ki value constructor par chhod di,
//          to Step 1 mein uski koi value hi nahi hogi.
//
//
// 3 Rules jo toot jayenge, agar constructor ko allow kar diya:
//
// 1. Timing Mismatch
//    static class load hote hi banta hai,
//    constructor object banne par chalta hai.
//    Constructor ke pehle static final khaali rahega,
//    Java ye allow nahi karta.
//
// 2. Reassignment Violation
//    final ko sirf ek hi baar value mil sakti hai.
//    Constructor har object par chalta hai.
//    Pehla object value dega, dusra object dobara value dega.
//    Ye dobara assign hoga, final ka rule toot jayega.
//
// 3. Access Before Instantiation
//    static ko bina object ke bhi access kar sakte ho.
//    Agar value constructor mein hoti,
//    to bina object ke us par kya milta?
//    Kuch nahi milta, kyunki constructor chala hi nahi.
//    Isliye static final ki value class load hote hi ready honi chahiye.
//
//
// Sahi jagah kahan hai?
// static final ki value sirf 2 jagah do:
// - Declaration par hi value do.
// - Ya static block mein value do.
// Constructor mein kabhi nahi.
//
//
// Ek line mein:
// Normal variable: pehle default value milti hai,
//                  constructor usko update karta hai.
// final variable: koi default value nahi milti,
//                 constructor usko pehli baar value deta hai.
// static final: koi default value nahi milti,
//               class load hote hi value milni chahiye,
//               isliye declaration par ya static block mein do,
//               constructor mein nahi.

/*
IMPORTANT CONCEPTS
- Upar diye gaye detailed Hinglish notes (final / blank final / static final / timing mismatch) bilkul waise hi rakhe gaye hain.
- PI har object ki alag copy hai kyunki static nahi hai; sahi design private static final double PI = 3.14 hota. Logic change nahi kiya, sirf note hai.
- Blank final ko har constructor me assign karna compulsory hai, warna compile error; ek se zyada baar assign bhi error hai.
- Edge case: radius negative bhi accept ho jayega - koi validation nahi hai; area/circumference method bhi nahi hai, sirf print hota hai.
- final reference ka matlab reference lock hai, object ke andar ki state phir bhi badal sakti hai (yahan primitive hai isliye poori value lock hai).

INTERVIEW QUESTIONS AND ANSWERS
Q1. What is a blank final variable?
A1. A final variable declared without a value; it must be assigned exactly once, typically in the constructor.
Q2. Why should PI be static final?
A2. Its value is the same for all objects, so one shared class-level copy saves memory and expresses a true constant.
Q3. Can static final be initialized in a constructor?
A3. No; it must be initialized at declaration or in a static block because it belongs to the class, loaded before any object.
Q4. Can a final variable be reassigned?
A4. No, reassignment is a compile-time error.
Q5. What naming convention is used for constants?
A5. UPPER_SNAKE_CASE, for example PI or MAX_VALUE.
*/
