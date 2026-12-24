package PatternPrinting;
// Mentor notes: Ulta star triangle hai; pehli row me n stars aur har row me ek kam hota hai.

import java.util.Scanner;

public class StarTri2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of star row triangle: ");
        int n=sc.nextInt();
        // i n se 1 tak ghatta hai; yahi har row ke stars ki count hai.
        for(int i=n; i>=1; i--){
            // Row me i stars print karo.
            for(int j=1; j<=i; j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }

}

/*
 * IMPORTANT CONCEPTS
 * - Decreasing pattern outer loop ko ulta chalakar bhi ban sakta hai.
 * - TRAINGL wale n+1-i method ka output bhi yahi hai; approach alag hai.
 * - Total stars n(n+1)/2 hote hain.
 * - n <= 0 par loop chalega hi nahi.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print an inverted star triangle?
 * Ans. Start with n stars and reduce the count by one in each row.
 *
 * Q2. How many stars are in the first row?
 * Ans. The first row contains n stars.
 *
 * Q3. What is another way to write this pattern?
 * Ans. Keep the outer loop increasing and use n plus 1 minus i as the inner loop limit.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared).
 *
 */
