// Mentor notes: Triangle me (i+j) ki parity se 1 aur 0 alternate print hote hain.
import java.util.Scanner;

public class binarytriangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        int n = sc.nextInt();
        // i = row; har row me i elements aayenge.
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=i ; j++) {
               // i+j even hai to 1, odd hai to 0.
               if((i+j)%2==0) {
                   System.out.print("1 ");
               }else {
                   System.out.print("0 ");
               }
            }

            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Parity check se bina extra variable ke alternate pattern banta hai.
 * - Pehla element 1 hai kyunki 1+1=2 even hai.
 * - static void main() naye Java style me hai; purane Java par standard main signature chahiye hoga.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does the alternating 1 and 0 pattern work?
 * Ans. It depends on whether the sum of the row and column indexes is even or odd.
 *
 * Q2. Why does the pattern start with 1?
 * Ans. Because for the first cell, i plus j equals 2, which is even.
 *
 * Q3. How many elements are printed in total?
 * Ans. The total is n into n plus 1 divided by 2.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
