package String;
// Mentor analysis: Ye file first non-repeating character ke liye placeholder hai, LeetCode homework. Approach: pehle frequency count karo, phir string ko dobara scan karke pehla character jiska count 1 hai wahi answer hai.

public class NonRepeatingCharacter15 {
    //home work leetcode
}

/*
 * IMPORTANT CONCEPTS
 * 1. Do pass lagte hain: pehle pass me frequency, dusre pass me order ke hisaab se pehla unique character.
 * 2. Frequency array lowercase ke liye 26 size ka hota hai; general case me HashMap ya LinkedHashMap use hota hai.
 * 3. LinkedHashMap insertion order maintain karta hai, isliye ek pass ke baad bhi first unique mil jata hai.
 * 4. Agar koi non-repeating character na ho to -1 ya empty return karna hota hai, problem ke hisaab se.
 * 5. Time O(n), space O(1) fixed alphabet ke liye.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the first non-repeating character?
 * Ans. First I count frequencies of all characters, then I scan the string again and return the first character whose count is one.
 *
 * Q2. Why do we need two passes?
 * Ans. The first pass builds complete frequencies, and the second pass respects the original order to find the first unique character.
 *
 * Q3. What if there is no non-repeating character?
 * Ans. Then we return -1 or an empty result depending on the problem statement.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n) because the string is traversed a constant number of times.
 */
