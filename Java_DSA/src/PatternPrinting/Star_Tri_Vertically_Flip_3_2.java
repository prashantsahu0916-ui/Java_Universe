package PatternPrinting;
// Mentor notes: Right-aligned star triangle hai; pehle spaces phir stars aate hain.

import java.util.Scanner;

public class Star_Tri_Vertically_Flip_3_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of star row triangle: ");
        int n=sc.nextInt();
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=n; j++){
//              if ((i+j) <= n)  System.out.print(" "+" ");         //method 1
//              else System.out.print("* ");
//            }
//            System.out.println();
//        }

        for(int i=1; i<=n; i++) {
            // Row i me n-i spaces, taaki stars right side align hon.
            for (int j = 1; j <=(n-i); j++) {
                System.out.print("  ");
            }
            // Phir i stars print karo.
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }


}

/*
 * IMPORTANT CONCEPTS
 * - Right alignment ke liye spaces + stars ka total har row me n rehta hai.
 * - Comment me method 1 bhi hai jo (i+j)<=n condition se space/star decide karta hai; output same hai.
 * - Spaces do characters ("  ") ke hain taaki star+space ki width se match karein.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print a right-aligned triangle?
 * Ans. Print n minus i spaces first and then i stars in row i.
 *
 * Q2. Why are two spaces printed for each blank?
 * Ans. To match the width of a star followed by a space and keep alignment correct.
 *
 * Q3. What is the total width of each row?
 * Ans. Each row has a total width of n cells.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
