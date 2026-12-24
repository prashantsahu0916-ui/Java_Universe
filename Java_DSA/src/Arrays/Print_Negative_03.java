package Arrays;

// Mentor analysis: User ke array me se sirf negative numbers print kiye gaye hain.

import java.util.Scanner;

public class Print_Negative_03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n = scan.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements:");
        for(int i=0; i<n; i++){
            arr[i] = scan.nextInt();
        }

        for(int i=0; i<n; i++){
           // Sirf negative element hi print hoga.
           if(arr[i]<0) System.out.print(arr[i]+" ");
        }

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Filtering ka matlab hai condition match karne wale elements ko chunna.
 * 2. 0 negative nahi hota, isliye print nahi hoga.
 * 3. Negative size dene par NegativeArraySizeException aayega.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print negative numbers from an array?
 * Ans. I traverse the array and print only those elements that are less than zero.
 *
 * Q2. Is zero considered negative?
 * Ans. No, zero is neither positive nor negative.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(n) because each element is checked once.
 *
 * Q4. How much extra space is used?
 * Ans. Only O(1) extra space is used.
 */
