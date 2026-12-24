package PatternPrinting;
// Mentor notes: Right-aligned number triangle hai; spaces ke baad 1 se row number tak numbers aate hain.

import java.util.Scanner;

public class Star_tri_ver_flip_3_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of star row triangle: ");
        int n=sc.nextInt();

        for(int i=1; i<=n; i++) {
            // Row i me n-i spaces print karo.
            for (int j = 1; j <=(n-i); j++) {
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                // Phir 1 se i tak numbers print honge.
                System.out.print(j+" ");
            }
            System.out.println();
        }

    }


}

/*
 * IMPORTANT CONCEPTS
 * - Spaces ki wajah se numbers right side align hote hain; har row ki total width n cells hai.
 * - NumberTriangle se farq sirf leading spaces ka hai.
 * - n >= 10 par do-digit numbers se alignment thoda bigad sakta hai.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How is a right-aligned number triangle printed?
 * Ans. Print leading spaces first, then numbers from 1 to the row number.
 *
 * Q2. How many spaces are printed in row i?
 * Ans. Row i has n minus i leading spaces.
 *
 * Q3. How is it different from a normal number triangle?
 * Ans. The numbers are shifted to the right using leading spaces.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
