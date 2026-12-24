package Arrays;

// Mentor analysis: Reversal trick se array ko left direction me d steps rotate kiya gaya hai.

import java.util.Scanner;

public class RotateArray15 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int n  = arr.length;
        //Rotate the array to left clock wise direction by d(intput from user) steps
        System.out.println("Enter the number of Stpes:");
        Scanner sc = new Scanner(System.in);
        int d = sc.nextInt();
        // d bada ho to effective rotation d % n hi hota hai.
        d=d%n;  //for only d>n bcz for when d is less than n , d value is a same

        // Pehle pehle d elements reverse karo.
        rotate(arr,0,d-1);
        rotate(arr,d,n-1);
        // Aakhir me poora array reverse karo.
        rotate(arr,0,n-1);
      for(int ele : arr)System.out.print(ele+" ");

    }
    public static void rotate(int arr[], int i, int j){
         while(i<j){
             int temp = arr[i];
             arr[i] = arr[j];
             arr[j] = temp;
             i++;
             j--;
         }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Left rotation ka reversal method: pehla part reverse, dusra part reverse, phir poora array reverse.
 * 2. d % n isliye hai kyunki n steps rotate karne par array wapas waisa hi ho jata hai.
 * 3. Edge case: negative d par logic sahi nahi hoga; n = 0 par d % n division by zero dega.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you rotate an array left by d steps?
 * Ans. I reverse the first d elements, reverse the remaining elements, and then reverse the whole array.
 *
 * Q2. Why do we take d modulo n?
 * Ans. Because rotating by n steps brings the array back to its original position.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(n) with O(1) extra space.
 *
 * Q4. What edge case should be handled?
 * Ans. Negative d and an empty array should be handled separately.
 */
