package PatternPrinting;
// Mentor notes: Upar wala hissa pyramid hai aur neeche wala uska ulta hissa; dono milkar diamond banta hai.

import java.util.Scanner;

public class Diamond_3_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of Diamond: ");
        int n = sc.nextInt();
        // Upar wale hisse me spaces kam aur stars zyada hote jayenge.
        int nsp = n - 1, nst = 1;
        // Pehle n rows: pyramid wala upper half.
        for (int i = 1; i <= n; i++) {             //lines
            for (int j = 1; j <= nsp; j++) {
                System.out.print("  ");       //spaces
            }
            for (int j = 1; j <= nst; j++) {
                System.out.print("* ");    //starts
            }
            nsp--;
            nst += 2;
            System.out.println();
        }

        nsp = 1;
        // Lower half sabse badi row ke ek step neeche se start hota hai.
        nst = (2 * n) - 3;
        // Neeche n-1 rows hain taaki middle row repeat na ho.
        for (int i = 1; i <= n - 1; i++) {  //lines
            for (int j = 1; j <= nsp; j++) { //spaces
                System.out.print("  ");
            }
            for (int j = 1; j <= nst; j++) {  //stars
                System.out.print("* ");
            }
            nsp++;
            nst -= 2;
            System.out.println();


        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Upper half me nsp-- aur nst += 2 hota hai; lower half me iska ulta hota hai.
 * - Middle row me 2n-1 stars hote hain aur total rows 2n-1 hoti hain.
 * - Lower half n-1 rows ka hai, warna sabse badi row do baar print ho jati.
 * - Edge case: n=1 par sirf ek star aayega; lower loop chalega hi nahi. n <= 0 par koi pattern nahi.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How is a diamond pattern divided?
 * Ans. It is divided into an upper pyramid and a lower inverted pyramid.
 *
 * Q2. Why does the lower half have n minus 1 rows?
 * Ans. To avoid printing the widest middle row twice.
 *
 * Q3. How many stars are in the middle row?
 * Ans. The middle row contains 2n minus 1 stars.
 *
 * Q4. What is the total number of rows?
 * Ans. The total number of rows is 2n minus 1.
 *
 */
