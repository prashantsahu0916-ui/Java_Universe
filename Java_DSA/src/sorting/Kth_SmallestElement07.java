package sorting;

// Mentor analysis: Ye abhi placeholder file hai: array ka kth smallest element nikalne wala GFG problem yahan solve karna baki hai.

// TODO: kth smallest element ka solution yahan likhna hai.
public class Kth_SmallestElement07 {
    //gfg
}

/*
 * IMPORTANT CONCEPTS
 * 1. Kth smallest ka matlab hai sorted order me k-th position wala element; k 1-based hota hai, yani k=1 sabse chhota.
 * 2. Duplicates par pehle clarify karo: kth smallest distinct value hai ya sorted array ka kth element, dono ke answer alag ho sakte hain.
 * 3. Simple approach: sort karke arr[k-1] lo, O(n log n) time.
 * 4. Max-heap of size k approach O(n log k) time aur O(k) space deta hai, bade stream ke liye achha hai.
 * 5. Quickselect average O(n) time deta hai lekin worst case O(n^2) ho sakta hai.
 * 6. Edge cases: k <= 0 ya k > n invalid hai; empty array par answer nahi hoga.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the kth smallest element by sorting?
 * Ans. I sort the array and return the element at index k minus one, which takes O(n log n) time.
 *
 * Q2. How does the heap approach work?
 * Ans. I maintain a max-heap of size k; its top is always the kth smallest element seen so far.
 *
 * Q3. What is Quickselect?
 * Ans. Quickselect is a selection algorithm based on partitioning, with average O(n) time complexity.
 *
 * Q4. What should you clarify about duplicates?
 * Ans. I should clarify whether kth smallest means the kth distinct value or the element at the kth position after sorting.
 *
 */
