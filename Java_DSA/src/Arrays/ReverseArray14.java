package Arrays;

// Mentor analysis: Two pointers se array ko bina extra array banaye ulta kiya gaya hai.

import static java.util.Collections.swap;

public class ReverseArray14 {
    public static void main(String[] args) {
      int[] arr = {5, 6, 7, 8, 9, 10};
      // i start par, j end par rakha hai.
      int i=0, j=arr.length-1;
      while(i<j){
         // Swap ke liye ek value temp me bachayi.
         int temp = arr[i];
         arr[i] = arr[j];
         arr[j] = temp;
          i++;
          j--;
      }
      for(int ele : arr)   System.out.print(ele+" ");

//        //another method
//        for(int i = 0; i < arr.length/2; i++){
//              int  temp = arr[i];
//              arr[i] = arr[(arr.length-1)-i];
//              arr[(arr.length-1)-i] = temp;
//        }
//        for(int ele : arr)   System.out.print(ele+" ");


    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Two-pointer technique me start aur end ke elements swap hote hain, phir pointers beech ki taraf badhte hain.
 * 2. Odd length me beech wala element apni jagah rehta hai.
 * 3. Upar wala Collections.swap import use nahi hua hai; wo List ke liye hota hai, int array ke liye nahi.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you reverse an array in place?
 * Ans. I use two pointers from both ends, swap the elements, and move the pointers towards the center.
 *
 * Q2. Why is extra space O(1)?
 * Ans. Only a temporary variable is used, and no new array is created.
 *
 * Q3. What happens to the middle element in odd length?
 * Ans. It stays in place because both pointers meet at the center.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n) because about half the elements are swapped.
 */
