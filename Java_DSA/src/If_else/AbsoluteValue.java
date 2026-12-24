package If_else;

import java.util.Scanner;

// Mentor notes: Ye program number ka absolute value print karta hai, matlab negative number
// ko positive bana kar. Do tarike dikhaye hain: pehle direct print, dusre me num ko hi
// badal kar.
public class AbsoluteValue {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        // User se ek integer number liya.
        int num = input.nextInt();
        // Number positive ya zero hai to wahi print karo.
        if (num >= 0) System.out.println(num);
        else  System.out.println(-1 * num); // that is use for negative numbers


        //other way
        // Dusra tarika: negative hai to num ko -1 se multiply karke positive kar do.
        if (num < 0) num *= -1;

        System.out.println(num); // this is not part of if condition
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Absolute value matlab number ki zero se distance, isliye result hamesha non-negative
 *    hota hai. |-5| = 5 aur |5| = 5.
 * 2. if-else me condition true hone par if block, warna else block chalta hai; dono ek
 *    saath nahi chalte.
 * 3. num *= -1 compound assignment hai, ye num = num * -1 ke barabar hai. Isse original
 *    value badal jati hai, jabki pehle tarike me num change nahi hota.
 * 4. Edge case: num = Integer.MIN_VALUE ho to -1 * num overflow karega kyunki +2147483648
 *    int me fit nahi hota. Aise case me long use karna chahiye (Math.abs(Integer.MIN_VALUE)
 *    bhi negative hi deta hai).
 * 5. Java me ready-made Math.abs(num) bhi available hai.
 * 6. Time Complexity: O(1). Space Complexity: O(1), kyunki sirf ek variable use ho raha
 *    hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the absolute value of a number?
 * Ans. The absolute value is the distance of a number from zero, so it is always non-
 *      negative. For example, the absolute value of minus five is five.
 *
 * Q2. How does an if-else statement work in Java?
 * Ans. Java first checks the condition. If it is true, the if block runs; otherwise, the
 *      else block runs. Only one of the two blocks executes.
 *
 * Q3. What does num *= -1 mean?
 * Ans. It is a compound assignment operator. It means num = num multiplied by minus one, so
 *      a negative number becomes positive.
 *
 * Q4. Is there a built-in method for absolute value in Java?
 * Ans. Yes, Math.abs() returns the absolute value of a number, for example Math.abs(-5)
 *      returns 5.
 *
 * Q5. What is the edge case with Integer.MIN_VALUE?
 * Ans. Its absolute value does not fit in an int, so negating it overflows and stays
 *      negative. We should use a long in that case.
 */
