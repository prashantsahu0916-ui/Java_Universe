package Arrays;

// Mentor analysis: Reversal trick se array ko right direction me d steps rotate kiya gaya hai.

import java.util.Scanner;

public class RotateRight {
        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
            int n  = arr.length;
            //Rotate the array to left clock wise direction by d(intput from user) steps
            System.out.println("Enter the number of Stpes:");
            Scanner sc = new Scanner(System.in);
            int d = sc.nextInt();
            // Effective rotation hamesha n se chhota rakho.
            d=d%n;  //for only d>n bcz for when d is less than n , d value is a same

            // Right rotation me pehle poora array reverse hota hai.
            rotate(arr,0,n-1);
            rotate(arr,0,d-1);
            rotate(arr,d,n-1);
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
 * 1. Right rotation ka order left se ulta hai: poora reverse, pehle d reverse, bacha hua reverse.
 * 2. Comment me left likha hai lekin code right rotation karta hai; naam aur code ko dhyaan se padho.
 * 3. Negative d aur khaali array edge cases hain.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you rotate an array right by d steps?
 * Ans. I reverse the whole array, then reverse the first d elements and the remaining elements separately.
 *
 * Q2. Why take d modulo n?
 * Ans. Because full rotations do not change the array, so only the remainder matters.
 *
 * Q3. What is the complexity?
 * Ans. Time is O(n) and extra space is O(1).
 *
 * Q4. How is right rotation different from left rotation?
 * Ans. The order of the three reversals is different.
 */
