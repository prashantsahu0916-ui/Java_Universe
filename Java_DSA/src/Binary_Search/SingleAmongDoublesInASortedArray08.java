package Binary_Search;
// Mentor analysis: Ye file GFG ke single element among doubles problem ke liye placeholder hai. Sorted array me har element do baar aata hai, sirf ek element ek baar; use binary search se nikalna hai.

public class SingleAmongDoublesInASortedArray08 {
//gfg
}

/*
 * IMPORTANT CONCEPTS
 * 1. Single element se pehle pairs even index se start hote hain (0-1, 2-3), uske baad pattern ulta ho jata hai.
 * 2. Mid ko even bana kar arr[mid] aur arr[mid+1] compare karo: barabar hon to single right me hai, warna left me ya mid par hai.
 * 3. XOR se bhi solution hai O(n) me, lekin sorted hone ka fayda binary search O(log n) deta hai.
 * 4. Array ki length hamesha odd hogi kyunki ek single element extra hai.
 * 5. Edge case: single element pehla ya aakhri ho sakta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the single element among doubles in a sorted array?
 * Ans. I use binary search on index parity: before the single element pairs start at even indexes, and after it the pattern shifts.
 *
 * Q2. Why does the pair pattern change after the single element?
 * Ans. Because the single element takes one extra position, shifting all following pairs by one index.
 *
 * Q3. What is the alternative XOR approach?
 * Ans. XOR of all elements cancels pairs and leaves the single element, but it takes O(n) time.
 *
 * Q4. What is the time complexity of the binary search approach?
 * Ans. It is O(log n).
 */
