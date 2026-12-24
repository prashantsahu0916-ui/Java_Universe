package Loops;

import java.util.Scanner;

// Mentor notes: Ye program number ke saare digits ka sum nikalta hai: har baar last digit
// nikal kar sum me jodte hain.
public class SumOfDigit {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a Number :");
        int n = input.nextInt();
        // Sum ki shuruaat 0 se hoti hai (additive identity).
        int sum=0;
        // Negative number ko positive kar lo, taaki digits negative na aayein.
        if(n<0) n=-n;
        while (n != 0){
            // Last digit nikalo aur sum me jod do. sum += x matlab sum = sum + x.
            sum += n%10;
            n/=10;

        }
            System.out.print(":The sum is " + sum);



    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Digit sum ka pattern wahi hai: n % 10 se last digit, n / 10 se bacha number, jab tak n
 *    zero na ho jaye.
 * 2. Negative number ko pehle positive karna achhi practice hai, warna digits negative
 *    aakar sum galat kar dete. Yahan wo check lagaya gaya hai.
 * 3. n = 0 par loop nahi chalta aur sum 0 print hota hai, jo sahi hai.
 * 4. Edge case: n = Integer.MIN_VALUE par n = -n overflow karega kyunki uska positive int
 *    me fit nahi hota.
 * 5. Digital root nikalna ho to sum ko tab tak repeat karte hain jab tak single digit na
 *    bache; uska shortcut formula bhi hai: 1 + (n - 1) % 9.
 * 6. Time Complexity: O(d), d = digits. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the sum of digits of a number?
 * Ans. I extract the last digit using n % 10, add it to the sum, and divide n by 10,
 *      repeating until n becomes zero.
 *
 * Q2. Why is the sum initialized to zero?
 * Ans. Because zero is the additive identity; adding digits to zero does not change their
 *      total.
 *
 * Q3. Why do we convert a negative number to positive first?
 * Ans. Because otherwise the extracted digits would be negative and the sum would be wrong.
 *
 * Q4. What is the digital root and how is it related?
 * Ans. The digital root is found by repeatedly summing digits until a single digit remains.
 *      It can also be calculated as 1 + (n - 1) % 9 for positive n.
 *
 * Q5. What is the time complexity of sum of digits?
 * Ans. It is O(number of digits), since each iteration handles one digit.
 */
