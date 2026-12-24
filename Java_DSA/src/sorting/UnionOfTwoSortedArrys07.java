package sorting;

// Mentor analysis: Ye abhi placeholder file hai: do sorted arrays ka union nikalne wala GFG homework yahan solve karna baki hai.

// TODO: do sorted arrays ke union ka solution yahan likhna hai.
public class UnionOfTwoSortedArrys07 {
//    hw gfg
}

/*
 * IMPORTANT CONCEPTS
 * 1. Union me dono arrays ke saare distinct elements sorted order me ek baar aate hain.
 * 2. Sorted arrays par merge jaisa two-pointer approach best hai: chhota element lo, barabar hon to ek baar lo aur dono pointer badhao. Time O(n+m).
 * 3. Duplicates skip karne ke liye last added element se compare karna zaroori hai, warna ek hi value kai baar aa sakti hai.
 * 4. HashSet approach unsorted par bhi chalta hai lekin result ko sort karna padega; sorted input ka fayda two-pointer hi uthata hai.
 * 5. Result store karne ke liye O(n+m) space lagega; uske alawa extra space O(1) hai. Edge cases: ek array empty ho ya dono me saare elements same hon.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the union of two sorted arrays?
 * Ans. I merge them with two pointers, always taking the smaller element and skipping duplicates.
 *
 * Q2. What is the time complexity of the union?
 * Ans. The time complexity is O(n plus m) because each element is processed once.
 *
 * Q3. How do you avoid duplicates in the union?
 * Ans. I compare each candidate with the last element added to the result and skip it if it is the same.
 *
 * Q4. Why not use a HashSet here?
 * Ans. A HashSet works, but since the arrays are already sorted, two pointers give sorted output without extra sorting.
 *
 */
