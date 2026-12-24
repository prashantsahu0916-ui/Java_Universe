package String;
// Mentor analysis: Ye file LeetCode 443 (String Compression) ke liye placeholder hai. Problem: characters ke group ko character + count me badlo, jaise aaabbc banega a3b2c; count 1 ho to sirf character likho, aur ye kaam same array me in-place karna hai.

public class LeetCode443StringCompression16 {
}

/*
 * IMPORTANT CONCEPTS
 * 1. Two pointers use hote hain: ek read pointer group count karne ke liye, ek write pointer compressed result likhne ke liye.
 * 2. Count 10 ya zyada ho to count ke har digit ko alag character ke roop me likhna padta hai, jaise a12 me '1' aur '2'.
 * 3. In-place solution O(n) time aur O(1) extra space deta hai, yahi is problem ki main demand hai.
 * 4. Edge case: single character ya saare alag characters hon to array waisa ka waisa rehta hai.
 * 5. Return value nayi length hoti hai, poora array nahi.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the string compression problem?
 * Ans. We replace each group of repeating characters with the character followed by its count, done in-place in the same array.
 *
 * Q2. Why do we use two pointers here?
 * Ans. One pointer reads and counts groups while the other writes the compressed result into the same array.
 *
 * Q3. How do we handle a count of 12?
 * Ans. We write each digit of the count as a separate character, so it becomes the character followed by '1' and '2'.
 *
 * Q4. What is the space complexity of the in-place solution?
 * Ans. It is O(1) extra space because we modify the given array itself.
 */
