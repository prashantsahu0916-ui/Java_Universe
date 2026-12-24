package Opps_02.first08;

/*
MENTOR ANALYSIS (Hinglish):
 * Naam CopyConstructor hai, lekin asal me ye copy constructor NAHI hai - ye object reference pass karke usi object ko modify karna dikhata hai.
 */

public class CopyConstructor08 {
    private int x ;
    private int y;
    public void setData(int i, int j) {
        x = i;
        y = j;
    }
    public void showData(){
        System.out.println(x+","+y);
    }
    public void incrementData(CopyConstructor08 p){ // p usi original object ka reference hai
        p.x++; // original object ki x badhegi
        p.y++;
    }
}

/*
IMPORTANT CONCEPTS:
- IMPORTANT BUG/NAAMING: Is class me koi constructor hi nahi hai, copy constructor to bilkul nahi. Asli copy constructor ConsOvld07 me tha.
- Java pass-by-value hai, lekin object ke case me reference ki value (copy) pass hoti hai, isliye p aur caller ka object ek hi heap object ko point karte hain.
- Isi liye p.x++ original object ko badal deta hai. Lekin p = new CopyConstructor08() karne se caller ka reference nahi badlega.
- Private fields p.x se access ho rahe hain kyunki same class ke andar private access allowed hai.
- incrementData instance method hai lekin this ka use nahi karta; static bhi ban sakta tha.
- Complexity O(1). Null pass karne par NullPointerException aayega.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Is this class really a copy constructor example?
A1. No. It has no constructor at all; it demonstrates passing an object reference to a method.
Q2. Is Java pass-by-value or pass-by-reference?
A2. Java is always pass-by-value; for objects, the value passed is a copy of the reference.
Q3. Why does p.x++ change the original object?
A3. Because p and the caller's reference point to the same heap object, so modifying fields through p affects that object.
Q4. Can a method access private fields of another object of the same class?
A4. Yes, private access is class-level in Java, not object-level, so same-class objects can access each other's private fields.
Q5. What happens if null is passed to incrementData?
A5. It throws a NullPointerException when p.x is accessed.
*/
