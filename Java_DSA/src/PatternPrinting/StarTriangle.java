package PatternPrinting;
// Mentor notes: Seedha star triangle hai; har row me pichli row se ek star zyada hota hai.

import java.util.Scanner;

public class StarTriangle {public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the value of star row triangle: ");
    int n=sc.nextInt();
    // i = row number.
    for(int i=1; i<=n; i++){
        // Row i me i stars print honge.
        for(int j=1; j<=i; j++){
            System.out.print("*"+" ");
        }
        System.out.println();
    }
}

}

/*
 * IMPORTANT CONCEPTS
 * - Triangle ki key condition inner loop me j<=i hai.
 * - Total stars n(n+1)/2 hote hain.
 * - Ye pattern aage ke complex patterns (pyramid, diamond) ki base hai.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print a star triangle?
 * Ans. In row i, print i stars using an inner loop that runs from 1 to i.
 *
 * Q2. How many stars are printed in total?
 * Ans. The total is n into n plus 1 divided by 2.
 *
 * Q3. Why is this pattern important?
 * Ans. It is the base for many advanced patterns like pyramids and diamonds.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
