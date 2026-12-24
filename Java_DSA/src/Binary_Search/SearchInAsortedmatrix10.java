package Binary_Search;
// Mentor analysis: Ye file sorted matrix me search ke liye placeholder hai. Agar har row sorted hai aur agli row ka pehla element pichli row ke aakhri se bada hai, to poori matrix ko ek 1D sorted array maan kar binary search lag sakta hai.

public class SearchInAsortedmatrix10 {

}

/*
 * IMPORTANT CONCEPTS
 * 1. Total elements m*n hain; index ko row = index / n aur column = index % n se nikalo.
 * 2. Binary search 0 se m*n-1 ke beech chalao, mid element matrix[row][col] se compare karo.
 * 3. Time O(log(m*n)), space O(1) hai.
 * 4. Agar sirf rows aur columns sorted hon (LeetCode 240 style), to top-right corner se staircase search O(m+n) lagta hai — dono problems alag hain.
 * 5. Empty matrix edge case pehle handle karo.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you search in a fully sorted matrix?
 * Ans. I treat the matrix as a single sorted array of m into n elements and apply binary search, converting index to row and column.
 *
 * Q2. How do you convert a flat index to row and column?
 * Ans. Row equals index divided by number of columns, and column equals index modulo number of columns.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(log of m into n).
 *
 * Q4. How is this different from searching a row-wise and column-wise sorted matrix?
 * Ans. In that case binary search on a flat array does not work; we use a staircase search from a corner in O(m plus n) time.
 */
