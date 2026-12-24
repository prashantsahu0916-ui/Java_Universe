package Loops;

import java.util.Scanner;

// Mentor notes: Ye program for loop se ek hi line 101 baar print karta hai aur loop ke baad
// i ki final value bhi print karta hai.
public class BasicLoop {
    public static void main(String[] args) {
            int i;
            // i 0 se 100 tak, matlab total 101 baar loop chalega (dono ends included).
            for (i = 0;i <= 100; i++) {
                System.out.println("I Love You ❤️ ");

            }
        // Loop khatm hone par i = 101 hai, kyunki i++ ke baad condition fail hui. i loop ke bahar declare hai isliye yahan accessible hai.
        System.out.println(i);
        }
    }

/*
 * IMPORTANT CONCEPTS
 * 1. For loop ke teen hisse hote hain: initialization (i = 0), condition (i <= 100), update
 *    (i++). Condition har iteration se pehle check hoti hai.
 * 2. i <= 100 aur i 0 se shuru, isliye iterations = 101, 100 nahi. Ye classic off-by-one
 *    point hai: count = end - start + 1.
 * 3. i loop ke bahar declare kiya gaya hai, isliye loop ke baad bhi uski value (101) print
 *    ho sakti hai. Agar i loop ke andar declare hota to bahar scope error aata.
 * 4. Loop tab rukta hai jab condition false ho jaye; last i++ ke baad i = 101 hota hai aur
 *    101 <= 100 false hai.
 * 5. Scanner import hai lekin use nahi hua; unused import se error nahi aata, sirf warning
 *    mil sakti hai.
 * 6. Time Complexity: O(n) jahan n iterations hain (yahan 101). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What are the three parts of a for loop?
 * Ans. Initialization, condition and update. Initialization runs once, the condition is
 *      checked before every iteration, and the update runs after every iteration.
 *
 * Q2. How many times does this loop run and why?
 * Ans. It runs 101 times, because i goes from 0 to 100 inclusive, and 100 - 0 + 1 is 101.
 *
 * Q3. Why can we print i after the loop here?
 * Ans. Because i was declared outside the loop, so its scope extends beyond the loop. Its
 *      final value is 101.
 *
 * Q4. What is an off-by-one error?
 * Ans. It is a common loop mistake where the loop runs one time more or one time less than
 *      intended, usually due to using < instead of <= or the wrong start value.
 *
 * Q5. When does a for loop stop?
 * Ans. It stops when the condition becomes false. Here that happens when i becomes 101.
 */
