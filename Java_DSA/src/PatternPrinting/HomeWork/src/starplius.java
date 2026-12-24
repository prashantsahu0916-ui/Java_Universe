// Mentor notes: Middle row aur middle column par stars aakar plus (+) ka shape banta hai.
import java.util.Scanner;

public class starplius {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        // m = rows, n = columns.
        int m = sc.nextInt();
        int n = sc.nextInt();
        for (int i = 1; i <=m ; i++) {
            for (int j = 1; j <=n ; j++) {
                // Middle row ya middle column hai to star print karo.
                if( i==(m/2)+1|| j==(n/2)+1) {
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
 * - Plus pattern = ek full middle row + ek full middle column.
 * - Center (m/2)+1 integer division se nikalta hai; odd size me exact center milta hai.
 * - Even size me exact center hota hi nahi; ye formula center se ek aage wali row/column chun leta hai.
 * - static void main() naye Java style me hai.
 * - Time Complexity O(m*n), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How is a plus pattern printed?
 * Ans. By printing stars in the middle row and the middle column.
 *
 * Q2. How is the middle row calculated here?
 * Ans. It is calculated as m divided by 2 plus 1 using integer division.
 *
 * Q3. What happens with even dimensions?
 * Ans. There is no single exact center, so the plus appears slightly off-center.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(m into n).
 *
 */
