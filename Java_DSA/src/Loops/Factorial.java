package Loops;

import java.util.Scanner;

// Mentor notes: Ye program n ka factorial nikalta hai: 1 x 2 x 3 x ... x n. Variable ka
// naam sum hai lekin asal me product store ho raha hai.
public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);;
        System.out.println("Enter a number: ");
        int n = input.nextInt();
        // Product ke liye shuruaat 1 se hoti hai (0 se shuru karte to hamesha 0 aata). Naam sum hai lekin kaam multiplication ka hai.
        int sum=1;
        // i 1 se n tak, har number ko product me multiply karo.
        for(int i=1;i<=n;i++){
            // Purana product x naya number = naya product.
            sum = sum*i;
        }
        System.out.println(sum);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Factorial n! = 1 x 2 x 3 x ... x n. 0! = 1 hota hai, aur ye code n = 0 par sahi 1 deta
 *    hai kyunki loop chalta hi nahi aur sum = 1 reh jata hai.
 * 2. Product wale variable ko 1 se initialize karte hain (multiplicative identity), sum
 *    wale ko 0 se (additive identity). Galat initial value poora answer bigaad deti hai.
 * 3. Overflow sabse bada edge case hai: 13! int range se bahar chala jata hai. long use
 *    karne par 20! tak sahi aata hai, usse bade ke liye BigInteger chahiye.
 * 4. Negative n par loop nahi chalega aur answer 1 print hoga, jabki negative ka factorial
 *    defined hi nahi hai. Input validation hona chahiye.
 * 5. Variable ka naam sum misleading hai; fact ya product naam zyada saaf hota. Naam kaam
 *    ko batana chahiye.
 * 6. Time Complexity: O(n). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the factorial of a number?
 * Ans. Factorial of n, written as n!, is the product of all positive integers from 1 to n.
 *      For example, 5! is 120, and 0! is defined as 1.
 *
 * Q2. Why is the product variable initialized with 1 and not 0?
 * Ans. Because 1 is the multiplicative identity. If we start with 0, multiplying anything
 *      gives zero and the answer would always be zero.
 *
 * Q3. At what point does int overflow in factorial?
 * Ans. 13! exceeds the int range, so int gives a wrong answer from 13 onwards. A long works
 *      up to 20!, and beyond that we need BigInteger.
 *
 * Q4. What does this program give for n = 0 and negative n?
 * Ans. For 0 it correctly gives 1 because the loop does not run. For negative numbers it
 *      also gives 1, which is wrong because factorial is not defined for negatives;
 *      validation is needed.
 *
 * Q5. What is the time complexity of this factorial program?
 * Ans. It is O(n), because the loop multiplies once for each number from 1 to n.
 */
