package Arrays;

// Mentor analysis: Poore array ko scan karke sabse badi value nikali gayi hai.

import java.util.Scanner;

public class Maximum_05 {
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int n = scan.nextInt();
         int [] arr = new int[n];
         System.out.print("Enter the elements of the array : ");
         for(int i=0; i<n; i++){
             arr[i] = scan.nextInt();
         }
         // Max ko sabse chhoti possible value se start kiya.
         int max  = Integer.MIN_VALUE;
         for(int i=0; i<n; i++){
             // Badi value milte hi max update kar do.
             if(arr[i]>max) max = arr[i];
         }
         System.out.println(max);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Maximum dhoondhne ke liye ek variable rakho aur har element se compare karo.
 * 2. Integer.MIN_VALUE se start karne se negative numbers wala array bhi sahi handle hota hai.
 * 3. Edge case: size 0 ho to answer MIN_VALUE print hoga, jo asal maximum nahi hai.
 * 4. Time Complexity: O(n). Extra Space: O(1), input array ke alawa.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the maximum element in an array?
 * Ans. I initialize max with the smallest possible value and update it whenever a larger element is found.
 *
 * Q2. Why not initialize max with zero?
 * Ans. Because if all elements are negative, zero would incorrectly remain the maximum.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(n) because the array is scanned once.
 *
 * Q4. What extra space is used?
 * Ans. Only O(1) extra space is used for the max variable.
 */
