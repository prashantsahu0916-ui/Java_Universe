package sorting;

// Mentor analysis: Ye abhi placeholder file hai: given sum wala pair dhundhne ka Two Sum GFG problem yahan solve karna baki hai.

// TODO: given sum wala pair dhundhne ka solution yahan likhna hai.
public class TwoSum05 {
    //gfg twwo sum pair with given sum
}

/*
 * IMPORTANT CONCEPTS
 * 1. Two Sum me do alag elements dhundhne hain jinka sum target ke barabar ho; ek hi element do baar use nahi kar sakte.
 * 2. Brute force har pair check karta hai: O(n^2) time, O(1) space.
 * 3. HashMap approach: har element ke liye complement = target - element pehle dekha hai ya nahi check karo. Average O(n) time, O(n) space.
 * 4. Agar array sorted hai to two-pointer approach O(n) time aur O(1) extra space deta hai, lekin original indexes chahiye hon to sorting se index kho jayenge.
 * 5. Edge cases: koi pair na mile, duplicates, negative numbers aur target ka double hone wala element sirf ek baar present ho.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you solve Two Sum efficiently?
 * Ans. I use a HashMap to store seen values and check whether the complement of the current element already exists.
 *
 * Q2. What is the complexity of the HashMap approach?
 * Ans. The average time complexity is O(n), and the space complexity is O(n).
 *
 * Q3. How do you solve Two Sum in a sorted array?
 * Ans. I use two pointers from both ends and move them based on whether the current sum is smaller or larger than the target.
 *
 * Q4. Can the same element be used twice?
 * Ans. No, the pair must use two different elements, even if their values are equal.
 *
 */
