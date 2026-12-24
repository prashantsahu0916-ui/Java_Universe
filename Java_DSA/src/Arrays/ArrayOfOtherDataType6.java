package Arrays;

// Mentor analysis: Ye file dikhati hai ki array sirf int ka nahi, char jaise dusre data type ka bhi ban sakta hai.

import java.util.Scanner;

public class ArrayOfOtherDataType6 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // char array ke default values null character hote hain.
        char[] arr = new char[3];
    char [] arr2 = {'a','s'};
    // Index 0 par pehla character a hai.
    System.out.println(arr2[0]);

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Array ka type uske elements ka type decide karta hai; char[] me characters store hote hain.
 * 2. new char[3] ke teeno elements default \u0000 hote hain, space nahi.
 * 3. Scanner banaya gaya hai lekin use nahi hua; ye sirf extra object hai.
 * 4. Time Complexity: O(1) access. Space Complexity: O(n) array ke liye.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Can an array store characters in Java?
 * Ans. Yes, a char array stores character values, and each element is accessed by index.
 *
 * Q2. What is the default value in a char array?
 * Ans. The default value is the null character, written as \u0000.
 *
 * Q3. Is an array size fixed in Java?
 * Ans. Yes, once an array is created, its length cannot be changed.
 *
 * Q4. How is array access complexity described?
 * Ans. Access by index is O(1) because the position can be calculated directly.
 */
