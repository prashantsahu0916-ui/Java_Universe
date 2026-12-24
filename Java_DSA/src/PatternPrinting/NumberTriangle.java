package PatternPrinting;
// Mentor notes: Har row me 1 se row number tak numbers print hote hain.

import java.util.Scanner;

public class NumberTriangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of number row triangle: ");
        int n=sc.nextInt();
        // i = row; har row me i numbers honge.
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                // j 1 se i tak jayega, isliye row 1 2 3 ... i hogi.
                System.out.print((j)+" ");
            }
            System.out.println();
        }
    }

}

/*
 * IMPORTANT CONCEPTS
 * - Inner loop j<=i triangle shape deta hai aur j print karne se har row 1 se start hoti hai.
 * - Floyd's Triangle se farq: wahan counting continue hoti hai, yahan har row 1 se restart hoti hai.
 * - Total numbers n(n+1)/2 hote hain.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How is a number triangle printed?
 * Ans. In row i, print numbers from 1 to i.
 *
 * Q2. How is it different from Floyd's Triangle?
 * Ans. Here every row restarts from 1, while in Floyd's Triangle counting continues across rows.
 *
 * Q3. How many numbers are printed in total?
 * Ans. The total is n into n plus 1 divided by 2.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
