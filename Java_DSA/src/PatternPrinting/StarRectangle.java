package PatternPrinting;
// Mentor notes: Rows aur columns ke hisaab se bhara hua star rectangle print hota hai.

import java.util.Scanner;

public class StarRectangle {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row and colon of the rectangle");
        int row = sc.nextInt();
        int col = sc.nextInt();
        // Outer loop rows ke liye hai.
        for( int i=1; i<=row; i++){ //kitni lines hogi
            // Inner loop har row me col stars print karta hai.
            for( int j=1; j<=col; j++){ //har line me kitna print hoga
                System.out.print("* ");
            }
            System.out.println();
        }

    }

}

/*
 * IMPORTANT CONCEPTS
 * - Ye sabse basic nested loop pattern hai: outer loop lines, inner loop har line ke stars.
 * - Total stars row*col hote hain.
 * - println() har row ke baad cursor ko next line par le jata hai; iske bina sab ek line me aayega.
 * - row ya col <= 0 par pattern print nahi hoga.
 * - Time Complexity O(row*col), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print a star rectangle?
 * Ans. Use an outer loop for rows and an inner loop for columns, printing a star in each cell.
 *
 * Q2. How many stars are printed in total?
 * Ans. The total number of stars is rows multiplied by columns.
 *
 * Q3. Why is println used after the inner loop?
 * Ans. To move the cursor to the next line after completing one row.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(rows into columns).
 *
 */
