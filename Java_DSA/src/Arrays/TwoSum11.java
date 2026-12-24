package Arrays;

// Mentor analysis: Har pair check karke dekha gaya hai ki koi do numbers ka sum target ke barabar hai ya nahi.

import java.util.Scanner;

public class TwoSum11 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Two Sum");
        System.out.println("Enter The Target Number: ");
        int target = scan.nextInt();
        System.out.println("Enter The Array Size: ");
        int n = scan.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Array Elements : ");
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        System.out.println(twoSum(arr, target));
    }
public static boolean twoSum(int[] arr, int target){
        for (int i = 0; i<arr.length; i++){
            // j, i ke aage se start hai taaki same element dobara na lein.
            for (int j = i+1; j<arr.length; j++){
                // Pair milte hi true return kar do.
                if (arr[i]+arr[j]==target) return true;
            }
        }
        return false;
}
}

/*
 * IMPORTANT CONCEPTS
 * 1. Ye brute force approach hai: har i ke liye uske aage ke saare j check hote hain.
 * 2. j = i+1 rakhne se ek hi element do baar use nahi hota aur duplicate pair bhi nahi banta.
 * 3. Better approach HashMap se O(n) me ho sakta hai: complement = target - arr[i] dhoondho.
 * 4. Time Complexity: O(n^2). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does this two-sum solution work?
 * Ans. It checks every pair of elements and returns true if any pair adds up to the target.
 *
 * Q2. Why does the inner loop start from i plus one?
 * Ans. To avoid using the same element twice and to avoid checking duplicate pairs.
 *
 * Q3. How can two-sum be optimized?
 * Ans. Using a HashSet or HashMap, we can check complements in O(n) time.
 *
 * Q4. What is the complexity of brute force?
 * Ans. Time is O(n squared) and extra space is O(1).
 */
