package PatternPrinting;
// Mentor notes: Har row me ek hi alphabet repeat hota hai; odd row me lowercase aur even row me uppercase aata hai.

import java.util.Scanner;

public class AlphabatSquare2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of patter of Alphabat: ");
        int n= input.nextInt();
        // i = row number; row decide karegi kaunsa letter print hoga.
        for(int i=1; i<=n; i++){
            // j = column; same row-letter ko n baar repeat karo.
            for(int j=1; j<=n; j++){
                // Odd row: 96+i se a, c, e...; even row: 64+i se B, D, F...
                if(i%2 == 1) System.out.print((char)(96+i)+ " ");
                else System.out.print((char)(64+i)+ " ");
            }
            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - ASCII: 'A'=65 aur 'a'=97 hota hai, isliye (char)(64+i) / (char)(96+i) kaam karta hai.
 * - Pattern row par depend karta hai, column par nahi; isliye poori row me same character dikhta hai.
 * - Edge case: n > 26 ho to letters ke baad wale ASCII characters aane lagenge, kyunki range check nahi hai.
 * - n <= 0 par koi row print nahi hogi. Scanner close nahi kiya gaya hai.
 * - Time Complexity O(n^2) hai kyunki n x n cells print hote hain; extra Space O(1) hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print alphabets using ASCII values in Java?
 * Ans. We can cast an integer ASCII value to char, for example (char)(64 + i) gives uppercase letters starting from A.
 *
 * Q2. Why does the same letter repeat in one row here?
 * Ans. Because the printed character depends only on the row index i, not on the column index j.
 *
 * Q3. What happens if n is greater than 26?
 * Ans. Characters beyond Z or z will be printed because the program does not validate the alphabet range.
 *
 * Q4. What is the time complexity of this pattern?
 * Ans. It is O(n squared) because the program prints n rows and n characters in each row.
 *
 */
