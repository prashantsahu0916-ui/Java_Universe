package sorting;

// Mentor analysis: Ye program adjacent pairs check karke batane ki koshish karta hai ki array ascending sorted hai ya nahi, lekin isme boundary aur repeated-print wale bugs hain.

public class CheckIfarryissorted_01 {
    public static void main(String[] args) {
        // Check karne wala sorted array.
        int[] arr = {1, 2, 3, 5, 7, 9};
        for (int i = 0; i <= arr.length - 1; i++) {
            // Current element next se bada hai to ascending order toot gaya.
            if (arr[i] > arr[i + 1]) {
                System.out.println("Array is not sorted");
                break;
            } else System.out.println("arry is sorted");
        }
    }
}
//funtion bana kar return le sakte hai gfg

/*
 * IMPORTANT CONCEPTS
 * 1. Ascending sorted check me har adjacent pair ke liye arr[i] <= arr[i+1] hona chahiye.
 * 2. Bug 1: loop i <= arr.length-1 tak jata hai, last iteration me arr[i+1] yani arr[arr.length] access hoga aur ArrayIndexOutOfBoundsException aayega. Sahi bound i < arr.length-1 hona chahiye.
 * 3. Bug 2: else har sahi pair par 'arry is sorted' print kar deta hai; final answer ek baar, loop ke baad ya boolean flag se dena chahiye.
 * 4. Empty ya single-element array by definition sorted mana jata hai.
 * 5. Sahi approach ki time complexity O(n) aur extra space O(1) hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you check whether an array is sorted?
 * Ans. I compare every adjacent pair; if any element is greater than the next one, the array is not sorted in ascending order.
 *
 * Q2. What is the time complexity of checking if an array is sorted?
 * Ans. The time complexity is O(n) because each adjacent pair is checked once.
 *
 * Q3. Why should the loop run till length minus two?
 * Ans. Because we access arr[i+1], so the last valid value of i is length minus two.
 *
 * Q4. Is an empty or single-element array sorted?
 * Ans. Yes, an empty array and a single-element array are considered sorted because there is no pair that violates the order.
 *
 * Q5. How would you return the result from a method?
 * Ans. I would return false as soon as a wrong pair is found, and return true after the loop finishes.
 *
 */
