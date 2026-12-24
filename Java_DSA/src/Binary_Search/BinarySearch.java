package Binary_Search;
// Mentor analysis: Ye file basic Binary Search aur first occurrence (GFG) ke liye placeholder hai. Binary search sorted array me mid se compare karke aadha hissa har step me hata deta hai.

public class BinarySearch {
//leetcode //gfg_firstoccurrese
}

/*
 * IMPORTANT CONCEPTS
 * 1. Binary search sirf sorted array par kaam karta hai; unsorted par result galat aayega.
 * 2. mid = lo + (hi - lo) / 2 likho taaki (lo + hi) overflow na ho.
 * 3. Target mid se chhota ho to hi = mid - 1, bada ho to lo = mid + 1, barabar ho to mil gaya.
 * 4. First occurrence ke liye milne par answer store karke hi = mid - 1 karke left side me aur dhundho.
 * 5. Time O(log n), space O(1) iterative version me; recursive version me stack ki wajah se O(log n) space.
 * 6. Element na mile to -1 return karte hain.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is binary search?
 * Ans. It is a searching algorithm for sorted arrays that repeatedly checks the middle element and discards half of the search space.
 *
 * Q2. Why do we write mid as lo plus hi minus lo divided by two?
 * Ans. To avoid integer overflow that can happen when lo plus hi exceeds the int range.
 *
 * Q3. How do you find the first occurrence using binary search?
 * Ans. When the target is found, store the index and continue searching in the left half.
 *
 * Q4. What is the time complexity of binary search?
 * Ans. It is O(log n) because the search space becomes half in every step.
 */
