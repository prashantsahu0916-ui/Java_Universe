package Basic_Chije;

/*
 * MENTOR ANALYSIS (Hinglish):
 * Number aur text (String) ka farak: bina quotes ke 69+1 ek calculation hai
 * jo 70 print karega, quotes ke andar "69+1" sirf text hai jo as-it-is print hoga.
 * Quotes lagte hi Java use calculate nahi karta.
 */

public class PrintingNumbers {
    static void main() { // entry point (Java 25 relaxed style, bina String[] args ke)
        System.out.println(69+1); //ye number hai // calculation hogi, print: 70
        System.out.println("69+1"); //ye text hai // String hai, print: 69+1
    }
}

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. Numeric literal vs String literal: 69 ek int hai, "69" ek String (text) hai.
 *    Dono dikhne me same lag sakte hain, lekin Java ke liye bilkul alag types hain.
 * 2. + operator ke do kaam: dono side number hon to addition, ek bhi side String
 *    ho to concatenation (jodna). Isi liye 69+1 = 70, lekin "69"+1 = "691".
 * 3. Left-to-right evaluation ka trap: System.out.println(69 + 1 + "x") pehle
 *    69+1 = 70 karega phir "70x" print karega, lekin println("x" + 69 + 1)
 *    "x691" print karega kyunki String milte hi baaki sab concatenation ban jata hai.
 * 4. println har type ko print kar sakta hai (method overloading) — int, double,
 *    char, String sab ke liye alag version hai, Java khud sahi wala chunta hai.
 * 5. Edge case: bahut bade int addition me overflow ho sakta hai, jaise
 *    2147483647 + 1 = -2147483648. Badi values ke liye long use karo.
 * 6. Complexity: O(1) time, O(1) space.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. What is the output of System.out.println(69 + 1) and println("69+1")?
 * A1. The first prints 70 because it is an arithmetic expression. The second
 *     prints 69+1 as text because anything inside double quotes is a String.
 *
 * Q2. What are the two roles of the + operator in Java?
 * A2. It performs addition when both operands are numeric, and string
 *     concatenation when at least one operand is a String.
 *
 * Q3. What does System.out.println("Sum: " + 5 + 3) print, and why?
 * A3. It prints Sum: 53. Evaluation goes left to right, so once a String is
 *     involved, the following + operations become concatenation, not addition.
 *     Writing "Sum: " + (5 + 3) would print Sum: 8.
 *
 * Q4. How can println accept int, String and double values?
 * A4. Through method overloading. The PrintStream class has multiple println
 *     methods with different parameter types, and the compiler picks the one
 *     matching the argument.
 *
 * Q5. What is integer overflow?
 * A5. When a calculation exceeds the int range of about -2.1 billion to
 *     2.1 billion, the value wraps around to the opposite side instead of
 *     giving an error. Using long avoids this for bigger values.
 */
