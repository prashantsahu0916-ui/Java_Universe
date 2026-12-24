package Loops;

import java.util.Scanner;

// Mentor notes: Ye program number ke digits count karta hai: har baar n ko 10 se divide
// karke ek digit kam karte hain aur count badhate hain.
public class CountDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a Number :") ;
        int n = input.nextInt();
        // 0 special case: n ko 2 bana diya taaki loop ek baar chale aur count 1 aaye.
        if(n==0) n=2; // for 0 becouse when n = 0 than 1 digit numberd
        int count = 0;
        // Jab tak number khatm na ho, digit kaato aur count badhao.
        while (n != 0) {
            // Integer division last digit hata deta hai, jaise 123 / 10 = 12.
            n = n / 10;
            count++;
        }
        System.out.print(count+": digit Number");
    }
    }

/*
 * IMPORTANT CONCEPTS
 * 1. Digit counting ka core idea: n / 10 har baar last digit hata deta hai. Jitni baar
 *    divide kiya, utne digits.
 * 2. n = 0 par while loop ek baar bhi nahi chalta, isliye count 0 aata, jabki 0 ek digit ka
 *    number hai. Isi liye code me n = 0 ko 2 bana kar count 1 karwaya gaya hai (koi bhi
 *    1-digit non-zero value chalti).
 * 3. Negative numbers par bhi ye kaam karta hai, kyunki -123 / 10 = -12 hota hai aur loop n
 *    != 0 tak chalta hai. Minus sign digit nahi gina jata.
 * 4. Alternative formula: digits = (int)Math.log10(n) + 1 (positive n ke liye), lekin loop
 *    wala tarika zyada saaf aur safe hai.
 * 5. Time Complexity: O(d) jahan d digits ki sankhya hai, matlab O(log10 n). Space
 *    Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you count the digits of a number?
 * Ans. I repeatedly divide the number by 10 using integer division and increase a counter
 *      each time, until the number becomes zero. The counter is the digit count.
 *
 * Q2. Why is zero a special case in digit counting?
 * Ans. Because the while loop does not run even once for zero, so the count stays zero, but
 *      zero actually has one digit. That is why it is handled separately.
 *
 * Q3. Does this logic work for negative numbers?
 * Ans. Yes, because integer division keeps reducing the number towards zero, for example
 *      -123 divided by 10 gives -12, and the loop ends at zero.
 *
 * Q4. What is the time complexity of counting digits?
 * Ans. It is O(number of digits), which is O(log n) in base 10, because each iteration
 *      removes one digit.
 *
 * Q5. Is there a mathematical formula for digit count?
 * Ans. Yes, for positive numbers, digits equal floor of log base 10 of n, plus one.
 */
