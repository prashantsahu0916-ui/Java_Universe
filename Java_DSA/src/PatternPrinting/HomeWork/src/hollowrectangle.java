// Mentor notes: Sirf boundary par stars print hote hain aur beech ka hissa khaali rehta hai.
import java.util.Scanner;

public class hollowrectangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        // m = rows, n = columns.
        int m = sc.nextInt();
        int n = sc.nextInt();
        for (int i = 1; i <=m ; i++) {
            for (int j = 1; j <=n ; j++) {
                // Boundary cell hai to star, warna do spaces.
                if(j==1 || j==n || i==1 || i==m) {
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }

            }

            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Boundary condition: pehli/aakhri row ya pehla/aakhri column.
 * - Prompt sirf first number bolta hai lekin program do numbers (m aur n) leta hai; prompt misleading hai, logic sahi hai.
 * - m ya n 1-2 ho to andar khaali jagah nahi bachegi.
 * - static void main() naye Java style me hai.
 * - Time Complexity O(m*n), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How is a hollow rectangle printed?
 * Ans. Stars are printed only on boundary cells and spaces are printed inside.
 *
 * Q2. What inputs does this program take?
 * Ans. It takes two inputs, the number of rows and the number of columns.
 *
 * Q3. What happens for very small sizes?
 * Ans. If rows or columns are 1 or 2, there is no hollow inner area.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(m into n).
 *
 */
