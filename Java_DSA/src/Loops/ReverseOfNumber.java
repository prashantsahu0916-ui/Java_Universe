package Loops;

import java.util.Scanner;

// Mentor notes: Ye program number ko ulta print karta hai: har baar last digit nikal kar
// print karte hain aur number ko 10 se divide karke chhota karte hain.
public class ReverseOfNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        // Jab tak digits bache hain, last digit nikalo aur print karo.
        while(n!=0){
            // % 10 last digit deta hai, jaise 123 % 10 = 3.
            int reverse = n%10;
            // / 10 last digit hata deta hai, jaise 123 / 10 = 12.
            n=n/10;
            System.out.print(reverse);
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Digit nikalne ka standard pattern: n % 10 se last digit, n / 10 se bacha hua number.
 *    Ye pattern reverse, sum of digits, count digits sab me kaam aata hai.
 * 2. Ye program reversed number ko variable me store nahi karta, seedha print karta hai.
 *    Isliye trailing zeros dikhenge: 1200 print hoga 0021. Agar store karna ho to rev = rev
 *    * 10 + digit formula use hota hai, jisme leading zeros gayab ho jate hain.
 * 3. n = 0 par loop chalega hi nahi aur kuch print nahi hoga, jabki 0 ka reverse 0 print
 *    hona chahiye tha. Ye edge case hai.
 * 4. Negative number par digits negative print honge, jaise -123 par -3-2-1 jaisa output
 *    aayega, kyunki Java me -123 % 10 = -3. Pehle Math.abs lena behtar hota.
 * 5. Variable ka naam reverse hai lekin usme sirf ek digit store hota hai; digit naam zyada
 *    sahi hota.
 * 6. Time Complexity: O(d), d = digits ki sankhya. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you extract the last digit of a number?
 * Ans. Using n % 10, because the modulus with 10 gives the last digit. Then n / 10 removes
 *      that digit.
 *
 * Q2. What is the difference between printing the reverse and storing it?
 * Ans. Printing shows every digit including zeros, so 1200 prints as 0021. Storing with rev
 *      = rev * 10 + digit gives the numeric reverse 21, where leading zeros disappear.
 *
 * Q3. What happens for n = 0 in this program?
 * Ans. The while loop never runs, so nothing is printed, although the reverse of 0 should
 *      be 0. That is an edge case to handle.
 *
 * Q4. How does this program behave for negative numbers?
 * Ans. The digits come out negative, like -3, -2, -1 for -123, because the remainder takes
 *      the sign of the dividend. Taking Math.abs first fixes the display.
 *
 * Q5. What is the time complexity of reversing a number?
 * Ans. It is O(number of digits), because each iteration processes one digit.
 */
