package Binary_Search;
// Mentor analysis: Ye file LeetCode 33 (Search in Rotated Sorted Array) ke liye placeholder hai. Sorted array kisi pivot par rotate ho gaya hai; target ko O(log n) me dhundhna hai bina array ko un-rotate kiye.

public class SerchInRotateArray09 {
    //leetcode
}

/*
 * IMPORTANT CONCEPTS
 * 1. Har step me ek half hamesha sorted hota hai; pehle check karo kaunsi half sorted hai.
 * 2. arr[lo] <= arr[mid] ho to left half sorted hai; target us range me hai to wahi jao, warna right jao.
 * 3. Right half sorted ho to usi tarah range check karke decide karo.
 * 4. Duplicates hon (LeetCode 81) to arr[lo] == arr[mid] par lo++ karna padta hai aur worst case O(n) ho jata hai.
 * 5. Time O(log n) distinct elements ke saath, space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you search in a rotated sorted array?
 * Ans. At each step one half is always sorted; I check if the target lies in the sorted half's range and move accordingly.
 *
 * Q2. How do you identify the sorted half?
 * Ans. If arr[lo] is less than or equal to arr[mid], the left half is sorted, otherwise the right half is sorted.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(log n) when elements are distinct.
 *
 * Q4. What changes if duplicates are present?
 * Ans. We may need to shrink the range by one when values are equal, making the worst case O(n).
 */
