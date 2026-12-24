package Loops;

import java.util.Scanner;

// Mentor notes: Ye program check karta hai ki number prime hai, composite hai, ya 1 ki
// tarah neither. 2 se n-1 tak koi divisor mila to composite.
public class CompositeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        // flag true matlab abhi tak koi divisor nahi mila, number prime maan kar chalo.
        boolean flag= true;
        for (int i = 2; i <n; i++)
        {
            // i se poora divide ho gaya to i ek factor hai, number composite hai.
            if( n%i == 0) {
                flag = false;
                // Ek factor milte hi loop rok do, aage check karne ki zaroorat nahi.
                break;
            }

        }
        // 1 special case hai: na prime, na composite.
        if(n==1)System.out.println("Neither prime Nor composite");
        else if (flag==false)System.out.println(n+" is a composite number");
        else System.out.println(n+" is prime number");
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Prime number ke sirf do factors hote hain: 1 aur khud. Composite ke 2 se zyada factors
 *    hote hain. 1 neither prime hai na composite.
 * 2. Flag variable ek common pattern hai: shuru me prime assume karo, divisor milte hi flag
 *    false karke break kar do.
 * 3. break loop ko turant khatm kar deta hai. Bina break ke bhi answer sahi aayega lekin
 *    faltu iterations chalenge.
 * 4. Edge case bug: n = 0 ya negative number par loop chalega hi nahi, flag true rahega aur
 *    program use prime bol dega, jo galat hai. n <= 1 ka check hona chahiye tha (yahan sirf
 *    n == 1 check hai).
 * 5. Optimization: i ko n tak nahi, sqrt(n) tak check karna kaafi hai, kyunki factor pairs
 *    me ek factor hamesha sqrt(n) se chhota ya barabar hota hai. Isse complexity O(n) se
 *    O(sqrt(n)) ho jati hai.
 * 6. Time Complexity: O(n) worst case (prime number par poora loop). Space Complexity:
 *    O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the difference between prime and composite numbers?
 * Ans. A prime number has exactly two factors, 1 and itself. A composite number has more
 *      than two factors. One is neither prime nor composite.
 *
 * Q2. Why do we use a boolean flag in this program?
 * Ans. The flag remembers whether any divisor was found. It starts as true, and if a
 *      divisor is found it becomes false, which tells us the number is composite.
 *
 * Q3. What does the break statement do here?
 * Ans. Break exits the loop immediately. Once one factor is found, we already know the
 *      number is composite, so checking further is unnecessary.
 *
 * Q4. How can we optimize this prime check?
 * Ans. We only need to check divisors up to the square root of n, because factors come in
 *      pairs and one factor is always less than or equal to sqrt(n). This reduces the
 *      complexity to O(sqrt(n)).
 *
 * Q5. What is the bug for n = 0 or negative numbers?
 * Ans. The loop never runs, so the flag stays true and the program wrongly calls it prime.
 *      We should handle n less than or equal to 1 as a special case.
 */
