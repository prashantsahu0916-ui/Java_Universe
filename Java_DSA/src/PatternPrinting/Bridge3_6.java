package PatternPrinting;
// Mentor notes: Pehle ek full star line, phir beech ka gap badhta hai aur dono side ke stars kam hote hain; bridge jaisa shape banta hai.

import java.util.Scanner;

public class Bridge3_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of Bridge: ");
        int n = sc.nextInt();
        // Sabse upar wali full line me 2n+1 stars print karo.
        for(int j=1; j<=(2*n+1); j++){
            System.out.print("*  ");
        }
        System.out.println();
        // nsp = beech ke spaces, nst = ek side ke stars.
        int nsp =  1, nst = n;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= nst; j++) {
                System.out.print("*  ");
            }
            for (int j = 1; j <= nsp; j++) {
                System.out.print("   ");
            }
            for (int j = 1; j <= nst; j++) {
                System.out.print("*  ");
            }
            // Har row me gap 2 badhega aur dono side se ek-ek star kam hoga.
            nsp +=2;
            nst--;
            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - Total width har row me 2*nst + nsp = 2n+1 rehti hai, isliye shape aligned rehta hai.
 * - nst har row me 1 kam aur nsp 2 zyada hota hai; ye bridge ke khulne jaisa effect deta hai.
 * - Star ke saath do spaces ("*  ") aur gap me teen spaces use hue hain taaki columns align rahen.
 * - n=1 par upar 3 stars aur neeche star-gap-star aayega. n <= 0 par pattern meaningful nahi hai.
 * - Time Complexity O(n^2) kyunki har row ki width O(n) hai; extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Why is the top row of length 2n plus 1?
 * Ans. Because each lower row has nst stars on both sides plus nsp spaces in the middle, and that total remains 2n plus 1.
 *
 * Q2. What do nsp and nst represent?
 * Ans. nsp is the number of spaces in the middle and nst is the number of stars on one side.
 *
 * Q3. How does the pattern change in each row?
 * Ans. The middle gap increases by two and the stars on each side decrease by one.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(n squared) because there are n rows and each row has O(n) width.
 *
 */
