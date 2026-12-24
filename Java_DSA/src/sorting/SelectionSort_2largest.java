package sorting;

// Mentor analysis: Ye abhi placeholder file hai: Selection Sort ke largest-first variant ka idea comment me likha hai, code likhna baki hai.

// TODO: largest element ko last me swap karne wala Selection Sort yahan likhna hai.
public class SelectionSort_2largest {
    //selection  sort (find largest first and swap with the last element and sort the arry)
}

/*
 * IMPORTANT CONCEPTS
 * 1. Idea: har pass me unsorted hisse ka sabse bada element dhundho aur use unsorted hisse ke last index se swap kar do; end wala hissa sorted banta jayega.
 * 2. Ye minimum-first Selection Sort ka mirror version hai, final array ascending hi milega.
 * 3. Time complexity har case me O(n^2), swaps zyada se zyada n-1, extra space O(1).
 * 4. Ye variant bhi generally stable nahi hai.
 * 5. Edge cases: single element par koi pass nahi chahiye; duplicates me maximum ka pehla ya aakhri index chunna result nahi badalta, bas stability par asar pad sakta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does the largest-first Selection Sort work?
 * Ans. In each pass I find the maximum element in the unsorted part and swap it with the last unsorted position.
 *
 * Q2. What is its time complexity?
 * Ans. The time complexity is O(n squared) in all cases.
 *
 * Q3. How is it different from the minimum-first version?
 * Ans. The minimum-first version builds the sorted part from the left, while this version builds it from the right.
 *
 * Q4. Is it stable?
 * Ans. No, it is generally not stable because long-distance swaps can reorder equal elements.
 *
 */
