package Loops;

import java.util.Scanner;

// Mentor notes: Ye program a ki power b (a^b) loop se nikalta hai: power ko b baar a se
// multiply karte hain.
public class PowerLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two number: ");
        // Pehla number a = base, dusra b = exponent (power).
        int a = input.nextInt();
        int b = input.nextInt();
        // Power ki shuruaat 1 se, taaki b = 0 par answer 1 aaye.
        int  power = 1;
        for(int i=1;i<=b;i++)
        {
            // Har iteration me ek baar aur a se multiply, total b baar.
            power = power * a;
        }
        System.out.print(power);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. a^b ka matlab hai a ko b baar multiply karna. Loop b baar chalta hai, isliye time
 *    complexity O(b) hai.
 * 2. power = 1 se shuru karna zaroori hai: b = 0 par loop nahi chalta aur answer 1 aata
 *    hai, jo sahi hai (a^0 = 1).
 * 3. Edge case: negative exponent (b < 0) par loop nahi chalega aur answer galat 1 aayega.
 *    Sahi answer fraction hoga, uske liye double chahiye.
 * 4. Overflow: bade a aur b par result int range se bahar chala jayega. long ya double
 *    (Math.pow) use karna behtar hai.
 * 5. Faster tarika: binary exponentiation (exponentiation by squaring) O(log b) me answer
 *    deta hai, kyunki har step me exponent aadha ho jata hai.
 * 6. Time Complexity: O(b). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you calculate a raised to the power b using a loop?
 * Ans. Initialize power to 1 and multiply it by a, b times, using a loop that runs from 1
 *      to b.
 *
 * Q2. Why is power initialized to 1?
 * Ans. Because a raised to the power 0 is 1. If b is zero, the loop does not run and the
 *      answer correctly stays 1.
 *
 * Q3. What happens with a negative exponent in this program?
 * Ans. The loop does not run, so it wrongly prints 1. The correct answer is a fraction, so
 *      we would need double and divide instead.
 *
 * Q4. How can we calculate power faster than O(b)?
 * Ans. Using binary exponentiation, also called exponentiation by squaring, which halves
 *      the exponent each step and works in O(log b) time.
 *
 * Q5. Which built-in method calculates power in Java?
 * Ans. Math.pow(a, b) returns the result as a double.
 */
