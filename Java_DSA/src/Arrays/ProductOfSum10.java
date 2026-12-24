package Arrays;

// Mentor analysis: File ka naam product/sum jaisa hai, lekin code asal me array ka minimum element nikalta hai.

import java.util.Scanner;

public class ProductOfSum10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //min of array
        int[] arr = {1, 2,4, 5, 6};
        // Pehle element ko abhi ke liye minimum maan liya.
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            // Chhoti value mile to min update karo.
            if(arr[i]<min) min=arr[i];
        }
        System.out.print(min+" ");

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Minimum ke liye pehle element se start karna tab sahi hai jab array khaali na ho.
 * 2. Edge case: khaali array par arr[0] ArrayIndexOutOfBoundsException dega.
 * 3. Naam aur kaam match nahi karte; interview me code padhkar bolna, naam dekhkar nahi.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the minimum element?
 * Ans. I start with the first element as min and update it whenever a smaller element appears.
 *
 * Q2. What happens with an empty array here?
 * Ans. Accessing arr[0] throws ArrayIndexOutOfBoundsException.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(n) because the array is scanned once.
 *
 * Q4. How is minimum similar to maximum?
 * Ans. Both use one tracking variable and a single scan; only the comparison direction changes.
 */
