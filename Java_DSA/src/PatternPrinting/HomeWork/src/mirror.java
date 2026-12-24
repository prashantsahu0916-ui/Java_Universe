// Mentor notes: Har row me pehle plus signs aur phir stars aate hain; stars ka hissa har row me badhta hai, right-aligned triangle jaisa.
import java.util.Scanner;

public class mirror {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        int n = sc.nextInt();
        for (int i = 1; i <=n ; i++) {
            // Har row me total n cells check honge.
            for (int j = 1; j <=n ; j++) {
                // i+j > n hai to star, warna plus; row badhne par stars badhte hain.
                if((i+j)>n)
                    System.out.print("* ");
                else System.out.print(" + ");
            }

            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Condition i+j>n ek diagonal boundary banati hai; uske right side stars aate hain.
 * - Row i me i stars aur n-i plus signs hote hain.
 * - Alignment issue: star "* " (2 width) hai lekin plus " + " (3 width) hai, isliye pattern thoda tedha dikh sakta hai.
 * - static void main() naye Java style me hai. n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What does the condition i plus j greater than n do?
 * Ans. It creates a diagonal boundary; cells beyond that boundary print stars.
 *
 * Q2. How many stars are in row i?
 * Ans. Row i contains i stars.
 *
 * Q3. Why can the alignment look uneven?
 * Ans. Because the star and plus strings have different widths.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared) because all n by n cells are checked.
 *
 */
