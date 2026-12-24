package PatternPrinting;
// Mentor notes: Middle row aur middle column par stars se plus (+) shape banta hai.

import java.util.Scanner;

public class StarPlus {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row and colon of the rectangle");
        // m = rows, n = columns.
        int m = sc.nextInt();
        int n = sc.nextInt();
        for( int i=1; i<=m; i++){
            for( int j=1; j<=n; j++){
                // Middle row ya middle column hai to star, warna space.
                if(i==(m+1)/2 ||  j==(n+1)/2)    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }

}

/*
 * IMPORTANT CONCEPTS
 * - Center (m+1)/2 aur (n+1)/2 se nikalta hai; odd size me exact center milta hai.
 * - Even size me ye formula center se pehle wali row/column chun leta hai, isliye plus thoda off-center dikhega.
 * - starplius wale (m/2)+1 formula se even case me result alag aata hai.
 * - m ya n <= 0 par pattern print nahi hoga.
 * - Time Complexity O(m*n), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print a plus pattern?
 * Ans. Print stars in the middle row and the middle column.
 *
 * Q2. How is the center calculated here?
 * Ans. The center row is m plus 1 divided by 2 and the center column is n plus 1 divided by 2.
 *
 * Q3. What happens with even dimensions?
 * Ans. The plus is slightly off-center because there is no single middle row or column.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(m into n).
 *
 */
