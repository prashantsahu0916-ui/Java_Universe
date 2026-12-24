package Methods;

// Mentor notes: Ye program return type ka use dikhata hai. prashun() method
// int return karta hai, isliye uski returned value ko print bhi kar sakte
// hain aur expression (3 + prashun()) me bhi use kar sakte hain.
public class Return_Type_05 {
    // Return type int hai, isliye method ke andar return 5; likhna zaroori hai.
    public static int prashun(){
        System.out.println("p");
        System.out.println("s");
        // Yahan se value 5 caller ko wapas jati hai aur method khatam ho jata hai.
        return 5;
    }
    public static void main (String[] args) {
        // Pehle method chala (p, s print), phir returned 5 print hua.
        System.out.println(prashun());
        // Method phir chala (p, s print), phir 3 + 5 = 8 print hua.
        System.out.println(3+prashun());
        // Standalone call: method chala (p, s print), returned 5 use nahi hua.
        prashun(); //stand alone call lagayi bas
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Return type batata hai ki method caller ko kis type ki value wapas
 *    dega. Yahan int hai, isliye har path par int value return karni padegi,
 *    warna compile-time error aayega: missing return statement.
 * 2. return statement do kaam karta hai: value caller ko deta hai aur method
 *    ko wahi khatam kar deta hai. return ke baad likha code unreachable hota
 *    hai aur compiler error deta hai.
 * 3. Returned value ko variable me store kar sakte hain, print kar sakte
 *    hain, ya expression me use kar sakte hain, jaise 3 + prashun() = 8.
 * 4. Standalone call me returned value ignore ho jati hai, ye galti nahi hai.
 *    Lekin method ke andar ka code (p aur s print) phir bhi poora chalta hai.
 * 5. Har call par method dobara execute hota hai. Is program ka output hoga:
 *    p, s, 5, p, s, 8, p, s (har ek alag line me).
 * 6. void method me return; bina value ke likh sakte hain sirf method se
 *    jaldi bahar nikalne ke liye, lekin return 5; void me nahi chalega.
 * 7. Time Complexity: O(1) per call. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the return type of a method?
 * Ans. The return type specifies the type of value a method gives back to
 *      its caller after finishing its work.
 *
 * Q2. What happens if a method with return type int does not return a value?
 * Ans. The compiler gives an error because every path of a non-void method
 *      must return a value of the declared type.
 *
 * Q3. Can we ignore the value returned by a method?
 * Ans. Yes, we can call a method as a standalone statement and ignore its
 *      returned value, although the method body still executes fully.
 *
 * Q4. What does the return statement do?
 * Ans. The return statement sends a value back to the caller and immediately
 *      ends the execution of the method.
 *
 * Q5. Can code written after a return statement execute?
 * Ans. No, code after a return statement in the same block is unreachable,
 *      and the Java compiler reports it as an error.
 *
 * Q6. How many times is prashun() executed in this program?
 * Ans. It is executed three times, once for each call in the main method.
 */
