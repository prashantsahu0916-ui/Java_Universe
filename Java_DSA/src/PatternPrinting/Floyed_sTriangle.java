package PatternPrinting;
// Mentor notes: Ye Floyd's Triangle hai; numbers 1 se continuously badhte hain aur har row me ek number zyada hota hai.

import java.util.Scanner;

public class Floyed_sTriangle{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of star row triangle: ");
        int n=sc.nextInt();
        // a poore pattern me continuously badhega, har row me reset nahi hoga.
        int a=1;
        for(int i=1; i<=n; i++){
            // Row i me i numbers print honge.
            for(int j=1; j<=i; j++){
                System.out.print(a+" ");
                // Number print karne ke baad next number ke liye a badha do.
                a++;
            }

            System.out.println();
        }
    }

}

/*
 * IMPORTANT CONCEPTS
 * - Floyd's Triangle ki pehchan hai ki counting agli row me wahi se continue hoti hai jahan pichli row khatam hui.
 * - Row i ka last number i(i+1)/2 hota hai.
 * - Bade n par numbers ki width badh jati hai, isliye alignment thoda bigad sakta hai.
 * - n <= 0 par kuch print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is Floyd's Triangle?
 * Ans. It is a triangular pattern where natural numbers are printed continuously, with one extra number in each row.
 *
 * Q2. Why is the counter declared outside the loops?
 * Ans. So that counting continues across rows instead of restarting from one in every row.
 *
 * Q3. What is the last number in row i?
 * Ans. It is i into i plus 1 divided by 2.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared) because about n squared by two numbers are printed.
 *
 */
