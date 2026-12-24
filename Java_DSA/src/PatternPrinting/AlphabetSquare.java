package PatternPrinting;
// Mentor notes: Har row me A se shuru hokar column ke hisaab se alphabets print hote hain.
import java.util.Scanner;

public class AlphabetSquare {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of a Alphabet: ");
        int n= input.nextInt();
        // i = row number; total n rows print hongi.
        for(int i=1; i<=n; i++){
            // j 0 se start hai taaki j+65 se A, B, C... bane.
            for(int j=0;j<n;j++){
                // Column badhne par alphabet bhi ek step aage badhta hai.
                System.out.print((char)(j+65)+" ");
            }
            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * - 'A' ka ASCII value 65 hai; j=0 par A, j=1 par B, isi tarah aage badhta hai.
 * - Har row same hoti hai kyunki character sirf column j par depend karta hai.
 * - Edge case: n > 26 par Z ke baad [, \, ] jaise characters aayenge; alphabet range check missing hai.
 * - n <= 0 par pattern print nahi hoga.
 * - Time Complexity O(n^2), extra Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Why does j start from 0 in this program?
 * Ans. Because adding 65 to 0 gives the ASCII value of A, which makes the alphabet sequence easy to generate.
 *
 * Q2. What is the ASCII value of capital A?
 * Ans. The ASCII value of capital A is 65.
 *
 * Q3. Why is every row identical?
 * Ans. The character depends only on the column index, so each row repeats the same A to ... sequence.
 *
 * Q4. How can we restrict the pattern to alphabets only?
 * Ans. We can validate that n is between 1 and 26 before printing the pattern.
 *
 */
