package Basic_Chije;

/*
 * MENTOR ANALYSIS (Hinglish):
 * User se radius input leke circle ka area (pi * r * r) calculate karna hai.
 * Scanner se double input liya hai taaki decimal radius (jaise 2.5) bhi chal sake.
 * Pi ki value 3.14 approx li hai — zyada accuracy chahiye to Math.PI use karo.
 */

import java.util.Scanner; // input lene ke liye Scanner class import ki

public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //for input // System.in = keyboard se input
        System.out.print("Enter the radius of the circle:"); // print = cursor same line par rahega

        double r = sc.nextDouble(); // decimal number padhega; int diya to bhi chalega (5 -> 5.0)
        System.out.println("The area of the circle is ");
        double a = r * r* 3.14; // area = pi * r^2 ; r*r isliye kyunki Java me ^ power operator nahi hota
        System.out.println(a);


    }
}

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. Scanner: java.util.Scanner keyboard (System.in) se input padhta hai.
 *    nextDouble() decimal number, nextInt() integer, next() ek word padhta hai.
 *    Galat type ka input (jaise radius me "abc") doge to InputMismatchException aayega
 *    aur program crash ho jayega — real code me validation lagta hai.
 * 2. double vs int: radius decimal ho sakta hai isliye double liya. Agar int lete
 *    to 2.5 jaisi value input hi nahi ho paati.
 * 3. 3.14 pi ki approx value hai. Math.PI (3.141592653589793) zyada accurate hai,
 *    interview/DSA me Math.PI prefer karo. 3.14 se answer thoda off aayega.
 * 4. r * r likha hai kyunki Java me power ke liye ^ operator nahi hota (^ XOR hai).
 *    Power chahiye to Math.pow(r, 2) bhi use kar sakte ho, par r*r faster aur simple hai.
 * 5. Edge case — negative radius: r = -5 doge to r*r positive ho jayega aur area
 *    sahi jaisa print hoga, jabki radius negative hona hi nahi chahiye. Program
 *    validate nahi karta, ye ek chhota sa bug/limitation hai.
 * 6. Scanner close karna achhi practice hai (sc.close()), lekin System.in wala
 *    Scanner close karne se System.in bhi band ho jata hai — chhote programs me
 *    aksar close nahi karte. Bade programs me try-with-resources use hota hai.
 * 7. Complexity: O(1) time, O(1) space — sirf ek calculation hai, koi loop nahi.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. How do you take input from the user in Java?
 * A1. Using the Scanner class from java.util. We create a Scanner object with
 *     System.in and call methods like nextInt() or nextDouble() depending on
 *     the type of input we expect.
 *
 * Q2. Why is radius stored in a double and not an int?
 * A2. Because radius can be a decimal value like 2.5. An int would not accept
 *     fractional input, and the area calculation would also lose precision.
 *
 * Q3. What is the difference between 3.14 and Math.PI?
 * A3. 3.14 is an approximate value of pi, while Math.PI is a built-in constant
 *     with much higher precision, so using Math.PI gives a more accurate area.
 *
 * Q4. What happens if the user enters text instead of a number?
 * A4. Scanner throws an InputMismatchException and the program terminates,
 *     unless we handle it with validation or a try-catch block.
 *
 * Q5. How do you calculate a power like r squared in Java?
 * A5. Either multiply the number by itself, r * r, or use Math.pow(r, 2).
 *     The ^ symbol is not a power operator in Java; it is the XOR operator.
 */
