package If_else;

import java.util.Scanner;

// Mentor notes: Ye program check karta hai ki diya gaya decimal number asal me integer hai
// ya nahi, jaise 5.0 integer hai lekin 5.5 nahi.
public class IsInteger {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        // Number double me liya taaki decimal part bhi aa sake.
        double num = input.nextDouble();
        // (int) cast decimal part kaat deta hai; cast ke baad bhi barabar hai to decimal part zero tha.
        if(num == (int)num)System.out.println("Number is Integer");
        else System.out.println("Number is Not Integer");

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. (int)num type casting hai: double ko int me badalne par decimal part truncate ho jata
 *    hai, round nahi hota. (int)5.9 = 5.
 * 2. Agar num == (int)num hai to matlab decimal part zero tha, isliye number integer hai.
 * 3. Edge case: bahut bade double (int range se bahar) par cast Integer.MAX_VALUE par
 *    saturate ho jata hai, isliye comparison galat result de sakta hai.
 * 4. Floating point precision: 0.1 jaise numbers exact store nahi hote, isliye double par
 *    == comparison aam taur par risky mana jata hai; yahan integer-value check ke liye ye
 *    common tarika hai.
 * 5. Alternative: num % 1 == 0 bhi check kar sakte hain, kyunki integer ka 1 se remainder
 *    zero hota hai.
 * 6. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you check whether a double value is an integer?
 * Ans. I cast it to int and compare. If the value equals its int cast, the decimal part was
 *      zero, so it is an integer.
 *
 * Q2. What does type casting from double to int do?
 * Ans. It truncates the decimal part without rounding. For example, casting 5.9 to int
 *      gives 5.
 *
 * Q3. Why is comparing doubles with == risky?
 * Ans. Because floating point numbers are stored approximately, so two values that look
 *      equal may differ slightly in memory.
 *
 * Q4. What is another way to check for an integer value?
 * Ans. We can check num % 1 == 0, because an integer leaves zero remainder when divided by
 *      1.
 *
 * Q5. What happens if the double is larger than the int range?
 * Ans. The cast saturates to Integer.MAX_VALUE, so the comparison may give a wrong result
 *      for very large values.
 */
