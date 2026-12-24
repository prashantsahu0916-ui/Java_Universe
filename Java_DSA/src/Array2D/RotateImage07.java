package Array2D;

// Mentor analysis: Ye placeholder hai — matrix ko 90 degree clockwise rotate karne ka plan comment me likha hai: pehle transpose, phir har row reverse.

// Rotate karne ka code yahan aayega.
public class RotateImage07 {
    //leetcode
    //1 st transpose
    //2nd reverse each row
}

/*
 * IMPORTANT CONCEPTS
 * 1. 90 degree clockwise rotation = transpose + har row reverse.
 * 2. Ye in-place trick sirf square matrix par kaam karti hai.
 * 3. Transpose me arr[i][j] aur arr[j][i] swap hote hain, sirf diagonal ke ek side par.
 * 4. Time Complexity: O(n^2). Extra Space: O(1) in-place rotation me.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you rotate a matrix 90 degrees clockwise in place?
 * Ans. First transpose the matrix, then reverse each row.
 *
 * Q2. Why does this work only for square matrices?
 * Ans. Because in-place transpose and rotation need the same number of rows and columns.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(n squared) because every element is moved.
 *
 * Q4. How much extra space is needed?
 * Ans. Only O(1) extra space is needed for in-place rotation.
 */
