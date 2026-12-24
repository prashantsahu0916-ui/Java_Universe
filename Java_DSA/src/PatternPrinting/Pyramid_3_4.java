package PatternPrinting;
// Mentor notes: Har row me pehle spaces phir odd number of stars aate hain; centered pyramid banta hai.

import java.util.Scanner;

public class Pyramid_3_4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of pyramid: ");
        int n=sc.nextInt();

        for(int i=1; i<=n; i++) {
            // Row i me n-i spaces, taaki stars center me aayein.
            for (int j = 1; j <=(n-i); j++) {
                System.out.print("  ");
            }
            // Row i me 2i-1 stars: 1, 3, 5, 7...
            for(int j=1; j<=(2*i-1); j++){        //  method 1
                System.out.print("* ");
            }
            System.out.println();
//        int nsp = n-1 , nst = 1;
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= nsp; j++) {
//                System.out.print("  ");
//            }
//            for (int j = 1; j <= nst; j++) {
//                System.out.print("* ");
//            }
//            nsp--;
//            nst += 2;
//            System.out.println();
        }

    }


}

/*
 * IMPORTANT CONCEPTS
 * - Pyramid ka formula: spaces = n-i, stars = 2i-1.
 * - Comment me dusra method (nsp/nst variables wala) bhi diya hai; dono ka output same hai.
 * - Aakhri row me 2n-1 stars hote hain aur koi leading space nahi hota.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the formula for a star pyramid?
 * Ans. In row i, print n minus i spaces followed by 2i minus 1 stars.
 *
 * Q2. Why are the number of stars always odd?
 * Ans. Because they increase by two in each row starting from one.
 *
 * Q3. How many stars are in the last row?
 * Ans. The last row has 2n minus 1 stars.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
