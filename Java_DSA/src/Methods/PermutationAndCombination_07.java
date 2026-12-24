package Methods;

import java.util.Scanner;

// Mentor notes: Ye program factorial method bana kar nPr (permutation) aur
// nCr (combination) nikalta hai. Dhyaan do: ncr wali line me ek bug hai
// (brackets missing hain), isliye nCr ka answer galat aayega. Neeche
// concepts wale section me is bug ko detail me samjhaya gaya hai.
public class PermutationAndCombination_07 {
    // x ka factorial: 1 x 2 x 3 x ... x x. fact(0) par loop nahi chalega, f=1 return hoga.
    public static int fact(int x){
        int f =1;
        for(int i=1; i<=x; i++){
            f = f*i;
        }
        return f;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // Pehle n, phir r input liya gaya hai (koi prompt print nahi hota).
        int n = input.nextInt();
        int r =  input.nextInt();

        // BUG: / aur * left-to-right chalte hain, isliye ye
        // (fact(n)/fact(r)) * fact(n-r) ban jata hai, sahi formula nahi.
        int ncr = fact(n)/fact(r)*fact(n-r);
        // nPr = n! / (n-r)!  -> ye line sahi hai.
        int npr = fact(n)/fact(n-r);
        System.out.println(npr);
        System.out.println(ncr);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Factorial: n! = 1 x 2 x 3 x ... x n, aur 0! = 1 hota hai. Isiliye f ko
 *    1 se start kiya gaya hai; fact(0) par loop ek baar bhi nahi chalta aur
 *    1 return ho jata hai, jo sahi hai.
 * 2. Permutation nPr = n! / (n-r)! hota hai (order matter karta hai).
 *    Combination nCr = n! / (r! x (n-r)!) hota hai (order matter nahi karta).
 * 3. BUG (logic change nahi kiya gaya, sirf note kiya gaya hai): ncr wali
 *    line me brackets nahi hain. Java me / aur * ki precedence barabar hoti
 *    hai aur ye left-to-right evaluate hote hain, isliye
 *    fact(n)/fact(r)*fact(n-r) ka matlab (fact(n)/fact(r)) * fact(n-r) hai.
 *    Sahi likhne ka tareeka hota: fact(n) / (fact(r) * fact(n-r)).
 *    Example: n=5, r=2 par sahi nCr = 10 hai, lekin ye code
 *    (120/2) x 6 = 360 dega. nPr wali line sahi hai: 120/6 = 20.
 * 4. Overflow ka bada risk hai: int me 12! = 479001600 tak sahi aata hai,
 *    13! int ki range se bahar ho jata hai aur galat (negative tak) value
 *    de deta hai. Bade n ke liye long use karo, wo bhi 20! tak hi sahi hai.
 * 5. Edge cases handle nahi hain: agar r > n ho to fact(n-r) negative number
 *    ka factorial banega, loop nahi chalega aur 1 return hoga, isliye answer
 *    chup-chaap galat aayega, error nahi. Negative n par bhi yahi hoga.
 *    Real code me pehle check lagana chahiye: n >= 0 aur 0 <= r <= n.
 * 6. fact() baar-baar call ho raha hai (fact(n) do baar, fact(n-r) do baar).
 *    Values ko variable me store karne se repeated kaam bachega.
 * 7. Time Complexity: fact(x) O(x) hai; poora program lagbhag
 *    O(n + r + (n-r)) = O(n) hai. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What are the formulas for nPr and nCr?
 * Ans. nPr equals n factorial divided by (n-r) factorial, and nCr equals
 *      n factorial divided by r factorial multiplied by (n-r) factorial.
 *
 * Q2. What is the difference between permutation and combination?
 * Ans. In permutation the order of selection matters, while in combination
 *      only the selection matters and the order does not.
 *
 * Q3. Why is fact(0) equal to 1 in this code?
 * Ans. Because f is initialized to 1 and the loop does not run for x equal
 *      to 0, so the method returns 1, which matches the definition 0! = 1.
 *
 * Q4. What is wrong with the expression fact(n)/fact(r)*fact(n-r)?
 * Ans. Division and multiplication have the same precedence and evaluate
 *      left to right, so it computes (fact(n)/fact(r)) multiplied by
 *      fact(n-r) instead of dividing by their product; brackets are needed
 *      around fact(r) * fact(n-r).
 *
 * Q5. Up to what value does int factorial work correctly?
 * Ans. Int factorial is correct up to 12 factorial; 13 factorial overflows
 *      the int range and gives a wrong result.
 *
 * Q6. What is the time complexity of the fact method?
 * Ans. The time complexity is O(x) because the loop runs x times, and the
 *      space complexity is O(1).
 */
