package Array2D;

// Mentor analysis: Ye placeholder hai — LeetCode 118 (poora Pascal triangle) aur 119 (ek row) yahan karna bacha hai.

// Pascal triangle banane ka code yahan aayega.
public class PascalTriangle09 {
    // leetcode 118
    //leetcode 119
}

/*
 * IMPORTANT CONCEPTS
 * 1. Pascal triangle me har row 1 se start aur 1 par end hoti hai.
 * 2. Beech wala element upar wale do elements ka sum hota hai: row[j] = prev[j-1] + prev[j].
 * 3. LeetCode 119 me sirf ek row chahiye, to pichli row rakhkar O(k) space me ho sakta hai.
 * 4. Poora triangle Time/Space: O(n^2). Ek row ke liye Time: O(k^2), Space: O(k).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How is Pascal triangle generated?
 * Ans. Each row starts and ends with one, and middle elements are sums of the two elements above them.
 *
 * Q2. What is the relation for an element?
 * Ans. It equals the sum of the element above-left and the element above-right.
 *
 * Q3. How can we get only the kth row?
 * Ans. By repeatedly building the next row from the previous row and keeping only one row in memory.
 *
 * Q4. What is the complexity for n rows?
 * Ans. Both time and space are O(n squared) for storing the full triangle.
 */
