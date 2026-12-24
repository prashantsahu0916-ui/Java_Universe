package Binary_Search;
// Mentor analysis: Ye file LeetCode 69 (Sqrt(x)) ke liye placeholder hai. Non-negative number ka integer square root nikalna hai bina built-in sqrt use kiye; binary search answer par lagta hai.

public class Sqrt07 {
    //leetcode
}

/*
 * IMPORTANT CONCEPTS
 * 1. Answer 0 se x ke beech hota hai; mid*mid <= x ho to mid possible answer hai aur right me bada dhundho.
 * 2. mid*mid overflow kar sakta hai, isliye long use karo ya mid <= x/mid check karo.
 * 3. x = 0 aur x = 1 edge cases hain, answer wahi number hota hai.
 * 4. Time O(log x), space O(1) hai.
 * 5. Newton method bhi ek approach hai lekin binary search interview me zyada clear hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the integer square root without using sqrt?
 * Ans. I binary search the answer between 0 and x, checking whether mid squared is less than or equal to x.
 *
 * Q2. How do you avoid overflow while squaring mid?
 * Ans. By using long for the multiplication or comparing mid with x divided by mid.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(log x) because the search range halves each time.
 *
 * Q4. What are the edge cases?
 * Ans. For x equal to 0 or 1, the answer is x itself.
 */
