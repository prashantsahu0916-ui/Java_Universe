package If_else;

import java.util.Scanner;

// Mentor notes: Ye program number ke even ya odd hone ka check karta hai. % 2 remainder se
// pata chalta hai: remainder 0 matlab even.
public class OddEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        // User se number liya.
        int n = input.nextInt();
        // 2 se divide karne par remainder 0 aaya to number even hai.
        if (n % 2 == 0) System.out.println("Even number");
            //this is a condition
        else System.out.println("Odd number");

        // Dusra check: remainder 1 aaya to odd. Note: negative odd numbers par ye fail hota hai, neeche concepts me dekho.
        if (n % 2 == 1) {
            System.out.println("Odd number");
            System.out.println("prashant");
        }
        // for only one line execution bracket is not required₹
        }
    }

/*
 * IMPORTANT CONCEPTS
 * 1. Even number 2 se poora divisible hota hai, isliye n % 2 == 0 even ki pehchan hai. Ye
 *    check negative numbers par bhi sahi kaam karta hai.
 * 2. Bug/edge case: dusra check n % 2 == 1 negative odd numbers par fail hota hai, kyunki
 *    Java me -3 % 2 = -1 hota hai, 1 nahi. Isliye odd check ke liye n % 2 != 0 zyada sahi
 *    hai.
 * 3. Java me % ka sign dividend (pehle number) ke sign jaisa hota hai, isliye negative
 *    number ka remainder negative aa sakta hai.
 * 4. Single statement ke liye if/else ke baad curly braces zaroori nahi hain, lekin ek se
 *    zyada statements hon to braces lagane padte hain, jaise dusre if me lagaye hain.
 * 5. Bitwise tarika: (n & 1) == 0 bhi even check karta hai, kyunki even number ka last bit
 *    0 hota hai.
 * 6. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you check if a number is even or odd in Java?
 * Ans. I use the modulus operator. If n % 2 == 0, the number is even; otherwise, it is odd.
 *
 * Q2. Why does n % 2 == 1 fail for negative odd numbers?
 * Ans. Because in Java the remainder takes the sign of the dividend, so -3 % 2 gives -1,
 *      not 1. That is why n % 2 != 0 is the safer odd check.
 *
 * Q3. Are curly braces compulsory with if-else?
 * Ans. No, they are optional for a single statement, but they are required when the block
 *      has more than one statement, and using them always is good practice.
 *
 * Q4. What is the bitwise way to check even or odd?
 * Ans. We can check (n & 1) == 0. If the last bit is zero, the number is even; if it is
 *      one, the number is odd.
 *
 * Q5. What is the time complexity of this check?
 * Ans. It is O(1), because it does a constant amount of work regardless of the input value.
 */
