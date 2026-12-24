package String;
// Mentor analysis: Ye program number ke digits count karta hai number ko string me convert karke. ""+n likhne se int string ban jata hai, phir length() digits ki sankhya de deta hai.

import java.util.Scanner;

public class CountNumber07 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();  // user se number liya
        String s = ""+n;    //"" this is a string of o length;
        System.out.println(s.length());
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. "" + n me empty string ke saath int jodne se poora result String ban jata hai, ye int-to-string conversion ka shortcut hai.
 * 2. s.length() digits count deta hai, lekin negative number me '-' sign bhi count ho jayega — ye edge case hai.
 * 3. Number 0 ke liye string "0" banti hai, length 1 aati hai, jo sahi hai.
 * 4. Loop se digits count karna bhi O(d) hai jahan d digits hain; string method bhi O(d) time aur O(d) space leta hai.
 * 5. Integer.toString(n) ya String.valueOf(n) zyada clear aur readable conversion hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you count digits of a number using String?
 * Ans. I convert the number to a string and use its length, which equals the number of digits.
 *
 * Q2. What happens for a negative number in this approach?
 * Ans. The minus sign is also counted in the length, so we should handle negative numbers separately.
 *
 * Q3. What are other ways to convert int to String?
 * Ans. We can use Integer.toString(), String.valueOf(), or simply concatenate with an empty string.
 *
 * Q4. What is the time complexity of this method?
 * Ans. It is O(d) where d is the number of digits in the number.
 */
