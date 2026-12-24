// Mentor notes: Rectangle ke dono diagonals par stars aate hain, X jaisa cross banta hai.
import java.util.Scanner;

public class starcross {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        // m = rows, n = columns.
        int m = sc.nextInt();
        int n = sc.nextInt();
        for (int i = 1; i <=m ; i++) {
            for (int j = 1; j <=n ; j++) {
                // i==j main diagonal hai; j==n+1-i anti-diagonal hai.
                if(i==j || j==n+1-i ) {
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
 * - X pattern do diagonal conditions ka OR hai.
 * - Square (m=n) me perfect X banta hai; rectangle me anti-diagonal n par based hai isliye shape clip/asymmetric ho sakta hai.
 * - Odd size me center cell dono diagonals par aata hai lekin ek hi star print hota hai.
 * - static void main() naye Java style me hai.
 * - Time Complexity O(m*n), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print an X pattern?
 * Ans. Print a star when the cell lies on the main diagonal or the anti-diagonal.
 *
 * Q2. What are the diagonal conditions?
 * Ans. The main diagonal is i equals j and the anti-diagonal is j equals n plus 1 minus i.
 *
 * Q3. Why does a square look better than a rectangle here?
 * Ans. Because both diagonals align symmetrically only when rows and columns are equal.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(m into n).
 *
 */
