package PatternPrinting;
// Mentor notes: Har row me 1 se n tak numbers print hote hain; number column par depend karta hai.

import java.util.Scanner;

public class NumberSquare {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of patter of Numbers: ");
        int n= input.nextInt();
        // i = row; total n rows.
        for(int i=1; i<=n; i++){
            for(int j=1;j<=n;j++){
                // j print ho raha hai, isliye har row 1 2 3 ... n hogi.
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Printed value column index j hai, isliye har row identical hoti hai.
 * - Agar i print karte to har row me row number repeat hota (NumberSquare2 jaisa).
 * - n >= 10 par do-digit numbers se alignment thoda bigad sakta hai.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Why is every row the same in this pattern?
 * Ans. Because the printed value depends only on the column index j.
 *
 * Q2. What will change if we print i instead of j?
 * Ans. Each row will repeat its own row number.
 *
 * Q3. How many numbers are printed in total?
 * Ans. A total of n squared numbers are printed.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
