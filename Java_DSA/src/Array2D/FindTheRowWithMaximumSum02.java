package Array2D;

// Mentor analysis: Har row ka sum nikal kar sabse zyada sum wali row dhoondhi gayi hai.

import java.util.Scanner;

public class FindTheRowWithMaximumSum02 {
    public static void main(String[] args) {
        int[][] arr = new int[3][4];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements of array ");
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        // Dhyaan do: maxSum 0 se start hai, negative rows me dikkat hogi.
        int maxSum =0;
        int row = -1;

        for(int i=0;i<3;i++){
            // Har row ke liye sum dobara 0 se start hota hai.
            int sum = 0;
            for(int j=0;j<4;j++){
                 sum+=arr[i][j];
                }
            if(maxSum<sum){
                maxSum=sum;
                row = i;
            }
        }
        System.out.println(maxSum+" "+row);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Har row ka sum alag se nikalna hai, isliye sum inner loop se pehle reset hota hai.
 * 2. BUG/edge case: saare numbers negative hon to koi row maxSum = 0 ko beat nahi karegi aur row -1 hi reh jayega. Integer.MIN_VALUE se start karna safer hai.
 * 3. Dimensions 3 aur 4 hard-coded hain; arr.length use karna zyada general hoga.
 * 4. Time Complexity: O(rows x columns). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the row with maximum sum?
 * Ans. I calculate the sum of each row and track the row with the largest sum.
 *
 * Q2. What is the bug with initializing maxSum to zero?
 * Ans. If all row sums are negative, no row will be selected and the answer remains invalid.
 *
 * Q3. How should maxSum be initialized?
 * Ans. With Integer.MIN_VALUE, so the first row always becomes the initial candidate.
 *
 * Q4. What is the complexity?
 * Ans. Time is O(rows multiplied by columns) and extra space is O(1).
 */
