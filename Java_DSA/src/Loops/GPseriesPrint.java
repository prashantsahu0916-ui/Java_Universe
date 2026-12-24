//GP = 1 2 4 8 .....
package Loops;

import java.util.Scanner;

// Mentor notes: Ye program Geometric Progression (GP) 1, 2, 4, 8, ... ke pehle n terms
// print karta hai. Har term pichle term ko ratio r = 2 se multiply karke banta hai.
public class GPseriesPrint {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        // Kitne terms print karne hain, wo n liya.
        int n=sc.nextInt();
        // a = pehla term, r = common ratio.
        int a=1, r=2;
        for(int i =1;i<=n;i++){
            System.out.print(a+" ");
            // Print ke baad next term ke liye a ko r se multiply karo.
            a=a*r;

        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. GP me har next term = previous term x r (common ratio). AP me difference judta hai, GP
 *    me ratio se multiply hota hai, isliye GP bahut tezi se badhta hai.
 * 2. Print pehle, update baad me - is order se pehla term 1 print hota hai. Order ulta ho
 *    to series 2 se shuru hogi.
 * 3. nth term ka formula: a x r^(n-1). Yahan a = 1, r = 2, isliye terms 2 ki powers hain:
 *    1, 2, 4, 8, 16...
 * 4. Overflow jaldi aata hai: 31st term ke aas-paas int overflow ho jayega. Bade n ke liye
 *    long use karna chahiye.
 * 5. n = 0 ya negative ho to kuch print nahi hoga.
 * 6. Time Complexity: O(n). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is a geometric progression?
 * Ans. A geometric progression is a sequence where each term is obtained by multiplying the
 *      previous term by a fixed common ratio. Here the ratio is 2.
 *
 * Q2. How is GP different from AP?
 * Ans. In an AP we add a fixed difference each time, while in a GP we multiply by a fixed
 *      ratio, so a GP grows much faster.
 *
 * Q3. What is the formula for the nth term of a GP?
 * Ans. The nth term is a multiplied by r raised to the power (n - 1), where a is the first
 *      term and r is the common ratio.
 *
 * Q4. Why does overflow happen quickly in this program?
 * Ans. Because the terms double every time, so they cross the int limit around the 31st
 *      term. Using long delays the overflow.
 *
 * Q5. What is the time complexity of printing n terms?
 * Ans. It is O(n), one iteration per term, with O(1) extra space.
 */
