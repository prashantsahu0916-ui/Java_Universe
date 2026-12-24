package PatternPrinting;
// Mentor notes: Sirf rectangle ki boundary par stars aate hain, beech khaali rehta hai.

import java.util.Scanner;

public class HollowRectangle {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row and colon of the rectangle");
        // m = rows, n = columns.
        int m = sc.nextInt();
        int n = sc.nextInt();
        // i row ko aur j column ko represent karta hai.
        for( int i=1; i<=m; i++){
            for( int j=1; j<=n; j++){
                // Pehli/aakhri row ya pehla/aakhri column hai to star, warna space.
                if(i==1 || i==m || j==1 || j==n)    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

    }

}

/*
 * IMPORTANT CONCEPTS
 * - Boundary condition pattern ka core hai: i==1 || i==m || j==1 || j==n.
 * - Beech me do spaces print hote hain taaki star ke width se alignment bana rahe.
 * - Edge case: m=1 ya m=2, ya n=1 ya n=2 ho to andar khaali jagah bachegi hi nahi, sab stars honge.
 * - Negative ya zero size par pattern print nahi hoga.
 * - Time Complexity O(m*n), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print a hollow rectangle?
 * Ans. Print a star only on the boundary cells and spaces for the inner cells.
 *
 * Q2. What is the boundary condition?
 * Ans. The cell is on the boundary if it is in the first or last row, or the first or last column.
 *
 * Q3. What happens when m or n is 1 or 2?
 * Ans. There is no inner area, so all printed cells are stars.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(m into n) because every cell of the rectangle is visited once.
 *
 */
