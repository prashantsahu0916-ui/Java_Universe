package PatternPrinting;
// Mentor notes: Har row me usi row ka number n baar repeat hota hai.

import java.util.Scanner;

public class NumberSquare2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of patter of Numbers: ");
        int n= input.nextInt();
        // i = row number, yahi value print bhi hogi.
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                // Column kuch bhi ho, row number i hi print hoga.
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Printed value row index i hai, isliye poori row me same number dikhta hai.
 * - NumberSquare se farq sirf itna hai ki wahan j print hota hai, yahan i.
 * - n >= 10 par alignment thoda bigad sakta hai.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Why does the same number repeat in a row?
 * Ans. Because the printed value is the row index i, which stays constant within a row.
 *
 * Q2. How is this different from printing j?
 * Ans. Printing j gives 1 to n in every row, while printing i repeats the row number.
 *
 * Q3. How many numbers are printed?
 * Ans. n squared numbers are printed.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
