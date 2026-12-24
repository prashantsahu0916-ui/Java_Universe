package sorting;

// Mentor analysis: Ye abhi placeholder file hai: saare zeros ko end me bhejne wala GFG problem, ArrayList wale homework ke saath, yahan solve karna baki hai.

// TODO: zeros ko end me bhejne ka solution yahan likhna hai.
public class MoveZeroAllToEnd_03 {
//    GfG
    //hw do by array list,
}

/*
 * IMPORTANT CONCEPTS
 * 1. Goal: non-zero elements ka relative order same rahe aur saare zeros end me chale jayein.
 * 2. Best approach two-pointer hai: ek pointer non-zero elements ko aage likhta hai, phir bachi jagah zeros se bhar do. Time O(n), extra space O(1), aur ye stable bhi hai.
 * 3. ArrayList wala homework approach pehle non-zero elements list me dalta hai phir zeros add karta hai; simple hai lekin O(n) extra space leta hai.
 * 4. Edge cases: array me zero hi na ho, saare zero hon, ya empty array ho.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you move all zeros to the end of an array?
 * Ans. I use a write pointer for non-zero elements, copy them forward in order, and fill the remaining positions with zeros.
 *
 * Q2. What is the complexity of the two-pointer approach?
 * Ans. The time complexity is O(n) and the extra space complexity is O(1).
 *
 * Q3. Does this approach preserve the order of non-zero elements?
 * Ans. Yes, because non-zero elements are copied forward in the same order they appear.
 *
 * Q4. What is the drawback of using an ArrayList for this problem?
 * Ans. It is simpler, but it uses O(n) extra space instead of doing the work in place.
 *
 */
