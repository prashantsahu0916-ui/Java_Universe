package Opps_02.first06;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye Ovld06 ke overloaded show() ko alag-alag argument types se call karke widening dikhata hai.
 */

public class UseOvld06 {
    public static void main(String[] args) {
        Ovld06 obj = new Ovld06(); // object banaya
        obj.show(10); // int me jayega
        obj.show('A'); // char nahi hai to next higher type int
        obj.show((byte)25); // short just next higher type
        obj.show("Hello"); // string
        obj.show(12.5f);  // float // f suffix zaroori, warna double hota
        
        
    }
}

/*
IMPORTANT CONCEPTS:
- obj.show(10) -> int exact match. obj.show('A') -> char overload nahi hai, isliye char int me widen hokar 65 print hoga.
- obj.show((byte)25) -> byte overload nahi hai, nearest wider short chuna jayega.
- 12.5f float hai; sirf 12.5 likhte to double hota aur yahan double overload nahi hai, compile error aata.
- Method selection object ke runtime type par nahi, argument ke compile-time type par hota hai.
- Complexity O(1); koi loop nahi hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Which method runs for show('A') and why?
A1. The int version runs because there is no char overload and char widens to int, printing 65.
Q2. Which method runs for show((byte)25)?
A2. The short version runs because byte widens to the nearest available type, short.
Q3. What if we call show(12.5) without f?
A3. It would not compile here because 12.5 is a double and there is no double overload; narrowing is not automatic.
Q4. When is the overloaded method chosen?
A4. At compile time, based on the declared types of the arguments.
Q5. What output does show(10) give?
A5. It calls the int overload and prints: In show with int :10
*/
