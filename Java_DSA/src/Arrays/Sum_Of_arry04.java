package Arrays;

// Mentor analysis: User ke diye array ke saare elements ka sum nikala gaya hai.

import java.util.Scanner;

public class Sum_Of_arry04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the array size");
        int n = scan.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter the elements of the array");
        for(int i=0; i<n; i++){
            arr[i] = scan.nextInt();
        }
        int sum=0;
        for(int i=0; i<n; i++){
            // Har element ko sum me jodte jao.
            sum += arr[i];
        }
        System.out.println(sum);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Sum ke liye accumulator variable 0 se start hota hai.
 * 2. Bade numbers ka sum int range se bahar ja sakta hai; tab long use karna chahiye.
 * 3. Negative size par exception aayega.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the sum of array elements?
 * Ans. I initialize sum to zero and add every element during one traversal.
 *
 * Q2. Why initialize sum with zero?
 * Ans. Zero is the identity for addition, so it does not change the result.
 *
 * Q3. When should long be used for sum?
 * Ans. When the total may exceed the int range.
 *
 * Q4. What is the complexity?
 * Ans. Time is O(n) and extra space is O(1).
 */
