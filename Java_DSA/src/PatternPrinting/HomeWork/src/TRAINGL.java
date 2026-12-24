// Mentor notes: Ye ulta star triangle hai; pehli row me sabse zyada stars aur har row me ek star kam hota hai.
import java.util.Scanner;

public class TRAINGL {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        int n = sc.nextInt();
        // i = row number.
        for (int i = 1; i<=n; i++) {
            // Row i me n+1-i stars: pehli row n, aakhri row 1.
            for (int j = 1; j <= n+1-i ; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Decreasing pattern ke liye inner loop ki limit row ke saath ghatti hai: n+1-i.
 * - Total stars n(n+1)/2 hote hain.
 * - static void main() bina String[] args ke hai; ye naye Java ka simplified main hai, purane version par compile issue aa sakta hai.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print a decreasing star triangle?
 * Ans. Reduce the number of stars by one in every row, for example by using n plus 1 minus i as the inner loop limit.
 *
 * Q2. How many stars are in the first and last rows?
 * Ans. The first row has n stars and the last row has one star.
 *
 * Q3. What is the total number of stars?
 * Ans. The total is n into n plus 1 divided by 2.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
