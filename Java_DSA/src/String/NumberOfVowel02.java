package String;
// Mentor analysis: Ye program string 'prashant' me vowels count karta hai. Har character ko charAt(i) se nikala aur a, e, i, o, u se compare karke count badhaya; answer 2 aayega (a, a).

public class NumberOfVowel02 {
    public static void main(String[] args) {
        String str = "prashant";
        int cunt = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);  // i-th index ka character nikala
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                cunt++;
            }
        }
        System.out.println(cunt);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. charAt(i) string ke i-th index ka character deta hai; index 0 se length-1 tak hota hai.
 * 2. Ye code sirf lowercase vowels count karta hai; uppercase vowels ke liye toLowerCase() ya extra conditions lagegi — ye edge case hai.
 * 3. Loop ek baar chalta hai isliye time O(n) hai, extra space O(1) hai.
 * 4. Vowels check karne ke liye "aeiou".indexOf(ch) != -1 bhi use kar sakte hain, code chhota ho jata hai.
 * 5. Galat index par charAt StringIndexOutOfBoundsException deta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you count vowels in a string?
 * Ans. I traverse each character using charAt() and increment the counter whenever the character is a, e, i, o, or u.
 *
 * Q2. What is the limitation of this code?
 * Ans. It counts only lowercase vowels, so uppercase vowels would be missed unless we convert the string to lowercase first.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(n) because every character is checked once.
 *
 * Q4. What does charAt() do?
 * Ans. It returns the character present at the given index of the string.
 */
