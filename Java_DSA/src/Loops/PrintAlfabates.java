package Loops;

// Mentor notes: Ye program A se Z tak alphabets unke ASCII codes ke saath print karta hai.
// (Class name me Alfabates spelling original hi rakhi hai.)
public class PrintAlfabates {
    public static void main(String[] args) {
        // Capital letters ke ASCII codes 65 (A) se 90 (Z) tak hote hain.
        for(int i=65;i<=90;i++){
            // (char)i code ko letter me badalta hai, saath me code bhi print ho raha hai.
            System.out.println((char)i+" "+i);
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Har character ka ek numeric code hota hai. Capital A-Z ke codes 65-90 aur small a-z ke
 *    97-122 hote hain. Digits '0'-'9' ke codes 48-57 hain.
 * 2. (char)i type casting hai: int code ko char me badalne par us code wala character milta
 *    hai.
 * 3. Loop char se bhi likh sakte hain: for (char ch = 'A'; ch <= 'Z'; ch++) - ye zyada
 *    readable hai kyunki magic numbers 65/90 nahi likhne padte.
 * 4. Capital aur small letter ke code me 32 ka farak hota hai, isiliye case conversion me
 *    +32 / -32 ka trick kaam karta hai.
 * 5. Time Complexity: O(26) matlab O(1), kyunki iterations fixed hain. Space Complexity:
 *    O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What are the ASCII codes of A and Z?
 * Ans. Capital A has code 65 and capital Z has code 90. Small a starts at 97 and small z
 *      ends at 122.
 *
 * Q2. How does (char) i work in this program?
 * Ans. It casts the integer code to a character, so the number 65 becomes the letter A when
 *      printed.
 *
 * Q3. How would you print alphabets without using numeric codes?
 * Ans. I would loop with a char variable: for (char ch = 'A'; ch <= 'Z'; ch++), which is
 *      more readable.
 *
 * Q4. What is the difference between uppercase and lowercase codes?
 * Ans. There is a difference of 32 between the code of a capital letter and its small
 *      letter, for example A is 65 and a is 97.
 *
 * Q5. What is the time complexity of this program?
 * Ans. It is O(1) in practice because it always runs a fixed 26 iterations.
 */
