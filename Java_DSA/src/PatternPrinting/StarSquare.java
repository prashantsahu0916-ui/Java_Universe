package PatternPrinting;
// Mentor notes: n rows aur har row me n stars; bhara hua star square banta hai.

import java.util.Scanner;

public class StarSquare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of a star square: ");
        int n= input.nextInt();
        // i = row; total n rows.
        for(int i=1; i<=n; i++){
            // Har row me n stars print honge.
            for(int j=1;j<=n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Square ke liye rows aur columns dono n hote hain.
 * - Total stars n^2 hote hain.
 * - StarRectangle ka special case hai jahan row = col = n.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How is a star square printed?
 * Ans. Print n stars in each of the n rows using nested loops.
 *
 * Q2. How many stars are printed in total?
 * Ans. A total of n squared stars are printed.
 *
 * Q3. How is it related to a star rectangle?
 * Ans. A square is a rectangle where the number of rows equals the number of columns.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
