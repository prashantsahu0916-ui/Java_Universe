package Array2D;

// Mentor analysis: Ye file abhi placeholder hai — matrix multiplication ka homework yahan likhna bacha hai, code abhi nahi hai.

// Yahan multiplication ka method aayega.
public class MultiplayMatrices_11 {
    // home work gfg
}

/*
 * IMPORTANT CONCEPTS
 * 1. Matrix multiplication me A ke columns, B ke rows ke barabar hone chahiye; result ka size A.rows x B.columns hota hai.
 * 2. Result[i][j] = A ki row i aur B ke column j ka dot product.
 * 3. Teen nested loops lagte hain: i, j aur k.
 * 4. Time Complexity: O(n^3) square matrix ke liye. Space: O(n^2) result ke liye.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. When can two matrices be multiplied?
 * Ans. When the number of columns in the first matrix equals the number of rows in the second matrix.
 *
 * Q2. How is one result element calculated?
 * Ans. It is the dot product of a row from the first matrix and a column from the second.
 *
 * Q3. What is the time complexity?
 * Ans. For square matrices it is O(n cubed) with the standard algorithm.
 *
 * Q4. What is the size of the result matrix?
 * Ans. It has rows of the first matrix and columns of the second matrix.
 */
