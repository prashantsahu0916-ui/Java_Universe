package Loops;

import java.util.Scanner;

// Mentor notes: Ye program even numbers print karne ka tarika dikhata hai, lekin dhyan do:
// loop 1 se 50 tak hai, isliye sirf 50 tak ke even numbers print honge, 100 tak ke nahi.
public class Even100 {
    public static void main(String[] args) {
        // Loop 1 se 50 tak hai, isliye even numbers bhi 50 tak hi aayenge (file name Even100 hai lekin limit 50 hai).
        for (int i = 1; i <= 50; i++) {
            // Sirf wahi number print karo jiska 2 se remainder 0 ho, matlab even.
            if (i % 2 == 0) {
                System.out.println(i);

//            for(int i = 2; i<=100; i=i+2){
//               System.out.println(i);
            }
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Naam Even100 hai lekin loop i <= 50 tak hai, isliye output 2, 4, 6, ..., 50 hoga. 100
 *    tak chahiye to limit 100 karni padegi. Code padhte waqt naam par nahi, condition par
 *    bharosa karo.
 * 2. Comment wala dusra tarika zyada efficient hai: i = 2 se shuru karke i += 2 karne se
 *    sirf even numbers par hi loop chalta hai, if check ki zaroorat hi nahi.
 * 3. Pehla tarika har number check karta hai (50 iterations, 25 print), dusra tarika seedha
 *    even numbers par jata hai (25 iterations). Dono ka output ek hai, dusra aadha kaam
 *    karta hai.
 * 4. Scanner import hai lekin use nahi hua, kyunki input liya hi nahi gaya.
 * 5. Time Complexity: O(n) jahan n limit hai. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What does this program actually print?
 * Ans. It prints even numbers from 2 to 50, because the loop runs from 1 to 50 and prints
 *      only numbers divisible by 2.
 *
 * Q2. What is the more efficient way to print even numbers?
 * Ans. Start from 2 and increase by 2 each time, i += 2. Then every value is already even
 *      and no if check is needed, so iterations are halved.
 *
 * Q3. How do you check if a number is even inside a loop?
 * Ans. By checking i % 2 == 0, which means the number is completely divisible by 2.
 *
 * Q4. What change is needed to print even numbers up to 100?
 * Ans. Change the loop condition from i <= 50 to i <= 100.
 *
 * Q5. What is the time complexity of both approaches?
 * Ans. Both are O(n) in big-O terms, but the step-of-2 approach does half the iterations,
 *      so it is faster in practice.
 */
