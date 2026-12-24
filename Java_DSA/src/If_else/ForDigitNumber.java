package If_else;

import java.util.Scanner;

// Mentor notes: Ye program check karta hai ki number four-digit hai ya nahi, aur saath me
// ye bhi ki wo 3 ya 5 se divisible hai ya nahi. && aur || logical operators ka practice
// hai.
public class ForDigitNumber {
    public static void main(String[] args) {
        System.out.print("Enter a Number: ");
        Scanner input = new Scanner(System.in);
        int num;
        // User se number liya.
        num = input.nextInt();

        // Four-digit matlab 1000 se 9999 ke beech; dono conditions true honi chahiye.
        if(num>999 && num<10000) System.out.print("Number is four digits");  //and(&&) Multiple condition, all condition must be true
        else System.out.println("Number is Not Fot digit");

           // % remainder deta hai; remainder 0 matlab divisible. Yahan ek condition bhi true ho to chalega.
           if(num%5 == 0 || num%3==0)System.out.print("Number is Divisible By 5 or 3");
           else System.out.print("Number is Not Divisible By 3 or 5");  // or(||) condition atleast one must be true






    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. && (logical AND) me saari conditions true honi chahiye. num > 999 && num < 10000
 *    matlab range 1000..9999.
 * 2. || (logical OR) me kam se kam ek condition true honi chahiye. Isliye 15 dono se
 *    divisible hone par bhi ek hi baar message print hoga.
 * 3. Short-circuit evaluation: && me pehli condition false ho to dusri check hi nahi hoti;
 *    || me pehli true ho to dusri skip ho jati hai. Isse performance aur safety dono milte
 *    hain.
 * 4. % modulus operator remainder deta hai. num % 5 == 0 ka matlab hai number 5 se poora
 *    divisible hai.
 * 5. Edge case: negative four-digit numbers jaise -1234 is check me fail honge kyunki -1234
 *    > 999 false hai. Negative bhi count karna ho to Math.abs(num) par check lagana padega.
 * 6. Boundary values 999, 1000, 9999, 10000 se test karna chahiye, yahi off-by-one galti
 *    pakadte hain.
 * 7. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the difference between && and || in Java?
 * Ans. && requires all conditions to be true, while || requires at least one condition to
 *      be true.
 *
 * Q2. What is short-circuit evaluation?
 * Ans. In &&, if the first condition is false, Java skips the rest. In ||, if the first is
 *      true, Java skips the rest, because the final result is already decided.
 *
 * Q3. How do you check if a number is divisible by 5?
 * Ans. We check number % 5 == 0, because the modulus operator gives the remainder and a
 *      zero remainder means complete divisibility.
 *
 * Q4. How would you check for a four-digit number including negatives?
 * Ans. I would take Math.abs(num) first and then check that it is greater than 999 and less
 *      than 10000.
 *
 * Q5. Which test values would you use for this program?
 * Ans. I would test the boundaries: 999, 1000, 9999 and 10000, because boundary values
 *      catch off-by-one errors.
 */
