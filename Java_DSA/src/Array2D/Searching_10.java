package Array2D;

// Mentor analysis: Ye placeholder hai — LeetCode 240, sorted 2D matrix me search, yahan karna bacha hai.

// Sorted matrix search ka code yahan aayega.
public class Searching_10 {
    //leecode 240
}

/*
 * IMPORTANT CONCEPTS
 * 1. LeetCode 240 me har row aur har column sorted hota hai.
 * 2. Top-right corner se start karo: value badi ho to left jao, chhoti ho to neeche jao.
 * 3. Har step me ek row ya ek column eliminate hota hai.
 * 4. Time Complexity: O(rows + columns). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you search in a row-wise and column-wise sorted matrix?
 * Ans. I start from the top-right corner and move left if the value is larger than target, or down if it is smaller.
 *
 * Q2. Why start from top-right?
 * Ans. Because one direction decreases values and the other increases values, so each step eliminates a row or column.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(rows plus columns).
 *
 * Q4. How is it different from binary search on each row?
 * Ans. The staircase method uses both row and column ordering together.
 */
