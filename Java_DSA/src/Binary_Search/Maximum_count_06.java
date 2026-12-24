package Binary_Search;
// Mentor analysis: Ye file LeetCode 2529 (Maximum Count of Positive and Negative Integers) ke liye placeholder hai. Sorted array me positive aur negative numbers ki count me se maximum nikalna hai; zero count nahi hota.

public class Maximum_count_06 {
    // leetcode homework
    // maximum count of positive integer and negative integer
}

/*
 * IMPORTANT CONCEPTS
 * 1. Array sorted hai isliye binary search se pehla positive aur aakhri negative ki boundary nikalo.
 * 2. Negative count = pehle zero/positive ka index; positive count = n - pehle positive ka index.
 * 3. Lower bound aur upper bound binary search yahan seedha kaam aata hai.
 * 4. Linear scan O(n) hai, binary search O(log n) — sorted hone ka fayda uthana hi point hai.
 * 5. Saare numbers zero hon to answer 0 hoga.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you solve maximum count of positive and negative integers?
 * Ans. Since the array is sorted, I use binary search to find the boundaries of negative and positive numbers and return the maximum count.
 *
 * Q2. How are zeros handled?
 * Ans. Zeros are neither positive nor negative, so they are not counted in either group.
 *
 * Q3. What is the time complexity with binary search?
 * Ans. It is O(log n) because we only find two boundaries using binary search.
 *
 * Q4. What is lower bound?
 * Ans. Lower bound is the first index where the element is greater than or equal to the target.
 */
