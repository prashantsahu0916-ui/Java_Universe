package If_else;

import java.util.Scanner;

// Mentor notes: Ye program number ke 3 aur 5 se divisible hone ke combination par alag-alag
// naam print karta hai. Ye FizzBuzz type ka classic logic hai, bas naam alag hain.
public class PrintName {
    public static void main(String[] args){
        System.out.print("Enter a Number : ");
        Scanner input = new Scanner(System.in);
        int n;
        // User se number liya.
        n = input.nextInt();
        // Sirf 3 se divisible, 5 se nahi -> pehla naam.
        if(n%3 == 0 && n%5 != 0)System.out.println("Yogesh");  //priority matter
        else if(n%5 == 0 && n%3 != 0)System.out.println("prashant");
        // Dono se divisible (matlab 15 se divisible) -> teesra naam.
        else if(n%5 == 0 && n%3 == 0 )System.out.println("Om");
        else System.out.println("shrjal");
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Har condition me dono checks (3 wala aur 5 wala) isliye lagaye hain taaki cases alag-
 *    alag rahein aur order ki galti na ho.
 * 2. Classic FizzBuzz me pehle dono-se-divisible wala case check karte hain, warna 15 pehle
 *    hi 3 wali condition me fas jayega. Yahan != 0 wale extra check ne wahi problem solve
 *    ki hai.
 * 3. else-if ladder me pehli true condition jeet-ti hai, isliye conditions ka order hamesha
 *    soch kar rakhna chahiye.
 * 4. n = 0 par dono remainders 0 honge, isliye 'Om' print hoga. Negative multiples par bhi
 *    % 3 == 0 sahi kaam karta hai.
 * 5. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the logic behind this program?
 * Ans. It checks divisibility by 3 and 5 in combination and prints a different name for
 *      each case: only 3, only 5, both, or neither.
 *
 * Q2. Why is the order of conditions important in FizzBuzz-type problems?
 * Ans. Because a number divisible by both 3 and 5 also satisfies the single conditions. If
 *      we check the single case first without excluding the other, the both case will never
 *      be reached.
 *
 * Q3. How does this code avoid that ordering problem?
 * Ans. Each single case also checks that the number is not divisible by the other, using !=
 *      0, so the cases do not overlap.
 *
 * Q4. What will this program print for 15 and for 7?
 * Ans. For 15 it prints Om, because 15 is divisible by both 3 and 5. For 7 it prints
 *      shrjal, because 7 is divisible by neither.
 *
 * Q5. What happens for n = 0?
 * Ans. Zero gives remainder zero for both 3 and 5, so the both-divisible case runs and it
 *      prints Om.
 */
