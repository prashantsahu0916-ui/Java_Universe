package Basic_Chije;

/*
 * MENTOR ANALYSIS (Hinglish):
 * Sabse common beginner confusion: 5/2 = 2.5 kyun nahi aaya?
 * Kyunki dono int hain, to division bhi int me hota hai aur decimal part
 * kat jata hai — result variable double hone se koi farak nahi padta,
 * calculation pehle hoti hai, assignment baad me.
 */

public class DivisionOfDataTypes {
    public static void main(String[] args) {
        double a = 5 / 2; // pehle 5/2 int division = 2, phir wo 2 double me convert hoke 2.0 banta hai
        System.out.println(a); // answer is 2 but why? // print hoga 2.0

        /*
        int/int = int
        double/int = double
        int/double = double
        double/double = double
         */
        double b = 5.0 / 2.0; // dono double hain, isliye sahi decimal division hoga
        System.out.println(b);// ans is 2.5
    }
}

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. Integer division: int / int ka result hamesha int hota hai, decimal part
 *    truncate (kat) jata hai — round nahi hota. 5/2 = 2, 7/2 = 3, 1/2 = 0.
 *    Negative me bhi truncation zero ki taraf hota hai: -5/2 = -2 (na ki -3).
 * 2. Evaluation order: pehle right side (5 / 2) calculate hota hai apne types
 *    ke hisaab se, phir result left side ke variable me assign hota hai.
 *    Isliye double a = 5/2 me a = 2.0 milta hai, 2.5 nahi.
 * 3. Decimal answer chahiye to kam se kam ek operand double banao:
 *    5.0/2, 5/2.0, ya (double)5/2 — teeno 2.5 denge. Ye DSA me average,
 *    percentage jaise calculations me sabse common bug hai.
 * 4. Type promotion rule: expression me sabse bada type jeet-ta hai.
 *    int + double = double, int + long = long, char + int = int.
 * 5. Division by zero: int me 5/0 par ArithmeticException aata hai aur program
 *    crash hota hai. Double me 5.0/0 = Infinity aur 0.0/0 = NaN milta hai,
 *    exception nahi aata.
 * 6. Complexity: O(1) time, O(1) space.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. Why does 5 / 2 give 2 in Java and not 2.5?
 * A1. Because both operands are integers, so Java performs integer division and
 *     truncates the fractional part. The result type depends on the operands,
 *     not on the variable it is assigned to.
 *
 * Q2. How do you get 2.5 from dividing 5 by 2?
 * A2. Make at least one operand a double, for example 5.0 / 2 or (double) 5 / 2.
 *     Then floating-point division happens and the result is 2.5.
 *
 * Q3. What is the result of -5 / 2 in Java?
 * A3. It is -2, because integer division truncates toward zero rather than
 *     rounding down. The fractional part is simply discarded.
 *
 * Q4. What happens when you divide by zero in Java?
 * A4. Integer division by zero throws an ArithmeticException. Floating-point
 *     division by zero does not throw; it gives Infinity, and 0.0 / 0 gives NaN.
 *
 * Q5. If int a = 5 and double b = 2, what is a / b and why?
 * A5. The result is 2.5 as a double, because when an int and a double are used
 *     together, the int is promoted to double before the operation.
 */
