package Binary_Search;
// Mentor analysis: Ye file LeetCode 852 (Peak Index in a Mountain Array) ke liye placeholder hai. Mountain array pehle badhta hai phir ghatta hai; peak wo index hai jahan sabse bada element hai.

public class PeakIIndexInmountainArray03 {
    //leetcode

}

/*
 * IMPORTANT CONCEPTS
 * 1. Mid par arr[mid] < arr[mid+1] ho to peak right side me hai, lo = mid + 1 karo.
 * 2. arr[mid] > arr[mid+1] ho to peak mid par ya left me hai, hi = mid karo.
 * 3. Loop lo < hi tak chalao; end me lo hi peak index hoga.
 * 4. Linear scan O(n) hai, binary search O(log n) deta hai kyunki slope monotonic parts me banta hai.
 * 5. Mountain array me peak hamesha exist karta hai aur dono ends peak nahi hote, ye guarantee problem deta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is a mountain array?
 * Ans. It is an array that strictly increases up to a peak and then strictly decreases.
 *
 * Q2. How do you find the peak index with binary search?
 * Ans. I compare the middle element with its next element: if it is smaller, the peak is on the right, otherwise it is on the left including mid.
 *
 * Q3. Why does binary search work on a mountain array?
 * Ans. Because the increasing and decreasing slopes tell us which side contains the peak.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(log n).
 */
