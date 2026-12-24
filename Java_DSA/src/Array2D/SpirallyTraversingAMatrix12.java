package Array2D;

// Mentor analysis: Ye placeholder hai — matrix ko spiral order me traverse karna yahan practice karna bacha hai.

// Spiral traversal ka code yahan aayega.
public class SpirallyTraversingAMatrix12 {
    // gfg
    // leetcode
}

/*
 * IMPORTANT CONCEPTS
 * 1. Spiral traversal me chaar boundaries rakho: top, bottom, left, right.
 * 2. Order hota hai: top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top.
 * 3. Har side ke baad boundary andar ki taraf badha do; single row/column par duplicate print se bacho.
 * 4. Time Complexity: O(rows x columns). Extra Space: O(1), output ke alawa.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you traverse a matrix in spiral order?
 * Ans. I maintain four boundaries and repeatedly traverse the top row, right column, bottom row, and left column while shrinking the boundaries.
 *
 * Q2. What edge case needs care?
 * Ans. Single row or single column matrices can cause duplicate printing if boundaries are not checked.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(rows multiplied by columns) because each element is visited once.
 *
 * Q4. How much extra space is used?
 * Ans. Only O(1) extra space apart from the output.
 */
