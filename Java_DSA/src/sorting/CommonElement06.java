package sorting;

// Mentor analysis: Ye abhi placeholder file hai: common elements, yani do arrays ke intersection, wala GFG problem yahan solve karna baki hai.

// TODO: do arrays me common elements nikalne ka solution yahan likhna hai.
public class CommonElement06 {
//    gfg
}

/*
 * IMPORTANT CONCEPTS
 * 1. Common elements ka matlab hai wo values jo dono arrays me present hon; duplicates ko ek baar print karna hai ya har occurrence, ye problem statement se confirm karna hota hai.
 * 2. Agar dono arrays sorted hon to two-pointer approach O(n+m) time aur O(1) extra space me kaam karta hai.
 * 3. Unsorted arrays ke liye HashSet approach average O(n+m) time deta hai, lekin O(n) extra space leta hai.
 * 4. Nested loop wala brute force O(n*m) hota hai aur bade input par slow padta hai.
 * 5. Edge cases: empty array, duplicates, negative numbers aur koi common element na hona.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find common elements in two sorted arrays?
 * Ans. I use two pointers, advance the pointer with the smaller value, and record the value when both pointers are equal.
 *
 * Q2. How do you find common elements in unsorted arrays?
 * Ans. I store one array in a HashSet and then check which elements of the second array exist in the set.
 *
 * Q3. What is the complexity of the HashSet approach?
 * Ans. The average time complexity is O(n plus m), and the extra space complexity is O(n).
 *
 * Q4. How do you handle duplicates in the intersection?
 * Ans. I clarify the requirement first; usually I use a set so each common value is reported only once.
 *
 */
