package Array2D;

// Mentor analysis: Ye placeholder hai — kisi bhi (rectangular bhi) matrix ka transpose, LeetCode 867, yahan karna bacha hai.

// Transpose ka code yahan aayega.
public class TransposeOfMatirx06 {
    //any matrix
//    leetcode 867
}

/*
 * IMPORTANT CONCEPTS
 * 1. Transpose me rows columns ban jati hain: result[j][i] = arr[i][j].
 * 2. Rectangular matrix ke liye naya array banana padta hai, size columns x rows.
 * 3. Square matrix ho to in-place swap bhi ho sakta hai.
 * 4. Time Complexity: O(rows x columns). Space: O(rows x columns) naye matrix ke liye.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the transpose of a matrix?
 * Ans. It is obtained by converting rows into columns, so element at i,j moves to j,i.
 *
 * Q2. What is the size of the transpose?
 * Ans. If the original is m by n, the transpose is n by m.
 *
 * Q3. When can transpose be done in place?
 * Ans. Only for square matrices, by swapping elements across the main diagonal.
 *
 * Q4. What is the complexity?
 * Ans. Time is O(m multiplied by n), with similar space for a new matrix.
 */
