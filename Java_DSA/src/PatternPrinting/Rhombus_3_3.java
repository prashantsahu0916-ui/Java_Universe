package PatternPrinting;
// Mentor notes: Har row me n stars hote hain lekin leading spaces kam hote jate hain; tedha rhombus/parallelogram shape banta hai.

import java.util.Scanner;

public class Rhombus_3_3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of Rhombus: ");
        int n=sc.nextInt();

            for(int i=1; i<=n; i++) {
        // Row i me n-i spaces; neeche jane par slant kam hota hai.
        for (int j = 1; j <=(n-i); j++) {
            System.out.print("  ");
        }
        // Har row me hamesha n stars print honge.
        for(int j=1; j<=n; j++){
            System.out.print("* ");
        }
        System.out.println();
    }

}


}

/*
 * IMPORTANT CONCEPTS
 * - Rhombus me stars ki count fixed (n) rehti hai, sirf indentation badalti hai.
 * - Pehli row sabse zyada right-shifted hoti hai, aakhri row bilkul left se start hoti hai.
 * - Total stars n^2 hote hain.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How is a rhombus pattern printed?
 * Ans. Print decreasing leading spaces followed by a fixed number of stars in each row.
 *
 * Q2. How many stars are in each row?
 * Ans. Each row contains exactly n stars.
 *
 * Q3. Why does the shape look slanted?
 * Ans. Because the leading spaces decrease by one in every row.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
