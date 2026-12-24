package PatternPrinting;
// Mentor notes: Triangle me 1 aur 0 alternate hote hain; (i+j) even ho to 1, odd ho to 0 print hota hai.

import java.util.Scanner;

public class BinaryTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of star row triangle: ");
        int n = sc.nextInt();
        // i = row; har row me i elements honge.
        for (int i = 1; i <= n; i++) {
            // j = column; triangle shape ke liye j <= i rakha hai.
            for (int j = 1; j <= i; j++) {
               // Row+column even hai to 1, warna 0; isse checker jaisa alternate pattern banta hai.
               if((i+j)%2==0) System.out.print("1" + " ");
               else System.out.print("0" + " ");
            }
            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Parity trick: (i+j)%2 se alternate 1/0 bina extra variable ke mil jata hai.
 * - Pehli row 1 se start hoti hai kyunki i=1, j=1 par sum 2 (even) hai.
 * - Total printed elements 1+2+...+n = n(n+1)/2 hote hain.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does this program alternate 1 and 0?
 * Ans. It checks the parity of i plus j; even gives 1 and odd gives 0.
 *
 * Q2. How many elements are printed for n rows?
 * Ans. The total is n into n plus 1 divided by 2.
 *
 * Q3. Why is the inner loop condition j <= i?
 * Ans. It increases the number of elements by one in every row, forming a triangle.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared) because the total printed elements grow quadratically.
 *
 */
