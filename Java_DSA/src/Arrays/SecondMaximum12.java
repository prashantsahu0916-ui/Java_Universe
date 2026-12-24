package Arrays;

// Mentor analysis: Pehle maximum, phir maximum se chhoti sabse badi value yani second maximum nikala gaya hai.

import java.util.Scanner;

public class SecondMaximum12 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,5};
        int max = Integer.MIN_VALUE;
        // Second max ko sabse chhoti value se start kiya.
        int smax =  Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max) max=arr[i];
        }
        for(int i=0;i<arr.length;i++){
            // Duplicate maximum ko second maximum nahi manna hai.
            if(arr[i]>smax && arr[i] != max) smax=arr[i];
        }
        System.out.println(max);
        System.out.println(smax);

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Ye distinct second maximum hai: 5,5 me second maximum 5 nahi, usse chhoti value hogi.
 * 2. Do alag scans lage hain; ek hi scan me bhi ho sakta hai.
 * 3. Agar saare elements barabar hon to smax MIN_VALUE hi reh jayega, jo asal answer nahi hai.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the second maximum element?
 * Ans. First I find the maximum, then I find the largest element that is not equal to the maximum.
 *
 * Q2. What does distinct second maximum mean?
 * Ans. It means duplicate maximum values are not counted as the second maximum.
 *
 * Q3. Can it be done in one pass?
 * Ans. Yes, by maintaining both max and second max together during one scan.
 *
 * Q4. What is the complexity?
 * Ans. Time is O(n) and extra space is O(1).
 */
