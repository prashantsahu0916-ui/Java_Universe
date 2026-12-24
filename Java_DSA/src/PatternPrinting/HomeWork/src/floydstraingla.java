// Mentor notes: Ye Floyd's Triangle hai; ek hi counter poore pattern me continuously badhta hai.
import java.util.Scanner;

public class floydstraingla {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        int n = sc.nextInt();
        // m counter hai jo har print ke baad badhega.
        int m = 1;
        for (int i = 1; i <=n; i++) {
            // Row i me i numbers print honge.
            for (int j = 1; j <=i ; j++) {
                    // Pehle m print hoga, phir m ki value 1 badh jayegi (post-increment).
                    System.out.print(m++ +" " );


            }

            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - m++ post-increment hai: pehle purani value print, phir increment.
 * - Counter loops ke bahar hai isliye counting rows ke beech continue rehti hai.
 * - static void main() naye Java style me hai.
 * - Bade numbers par alignment bigad sakta hai kyunki width fix nahi hai.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is Floyd's Triangle?
 * Ans. It is a triangle of continuously increasing natural numbers.
 *
 * Q2. What does m++ do in the print statement?
 * Ans. It prints the current value of m first and then increments m by one.
 *
 * Q3. Why is the counter outside the loops?
 * Ans. So the counting continues from one row to the next.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
