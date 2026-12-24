package Arrays;

// Mentor analysis: 1 se n+1 tak ki series ka expected sum nikal kar missing number dhoondha gaya hai.

import java.util.Scanner;
//  isme error hai baad me check karna kaha dikkat hai
public class Missing_in_Array16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr = {1,2,3,5,6,7,8,9};
      System.out.print("The missing element of the array is: "+printMissing(arr));
    }
    public static int printMissing(int[] arr){
        int n = arr.length; //total number of element in arry is n+1
       // 1 se n+1 tak ka total sum formula se nikala.
       int sum = (n+1)*(n+2)/2;                                      //  n*(n+d)/2
        int arrSum=0;
        for(int ele : arr){
            arrSum = arrSum + ele;
        }
        // Expected sum minus actual sum = missing number.
        int missing = sum-arrSum;
        return missing;
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Ye trick tab kaam karti hai jab numbers 1 se n+1 tak hon aur exactly ek number missing ho.
 * 2. Formula n*(n+1)/2 hai; yahan total numbers n+1 hain isliye (n+1)*(n+2)/2 use hua hai.
 * 3. Duplicate number ho ya range alag ho to answer galat hoga. Bade n par int overflow bhi ho sakta hai, long safer hai.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find one missing number from 1 to n+1?
 * Ans. I calculate the expected sum using the arithmetic series formula and subtract the actual array sum.
 *
 * Q2. What assumption does this method make?
 * Ans. It assumes exactly one number is missing and there are no duplicates.
 *
 * Q3. Why can overflow happen?
 * Ans. The sum grows roughly with n squared, so a large n can exceed the int range; long is safer.
 *
 * Q4. What is the complexity?
 * Ans. Time is O(n) and extra space is O(1).
 */
