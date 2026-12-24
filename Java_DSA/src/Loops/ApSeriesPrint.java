//Q. Display this AP 2, 5, 8, 11, .....
package Loops;

import java.util.Scanner;

// Mentor notes: Ye program Arithmetic Progression (AP) 2, 5, 8, 11, ... ke pehle n terms
// print karta hai. Har term me common difference d = 3 judta hai.
public class ApSeriesPrint {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
           // Kitne terms print karne hain, wo n liya.
           int n=input.nextInt();
//        for(int i=2; i<=3*n-1; i=i+3){  //nth tern is = a+(n-1)d
//            System.out.print(i+" ");
//
//        }
        // a = pehla term, d = common difference.
        int a=2, d=3;
        for(int i=1;i<=n;i++){
            // Pehle current term print karo, phir a ko d se badhao.
            System.out.print(a+" ");
            a=a+d;
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. AP me har next term = previous term + d. Yahan a = 2, d = 3, isliye series 2, 5, 8,
 *    11, ... banti hai.
 * 2. Loop i = 1 se n tak chalta hai, matlab exactly n terms print hote hain. Print pehle,
 *    update baad me - ye order galat ho to series 5 se shuru ho jayegi.
 * 3. Comment wala dusra tarika nth term formula use karta hai: nth term = a + (n-1)d,
 *    isliye last term 3n - 1 tak loop chalaya gaya tha.
 * 4. Edge case: n = 0 ya negative ho to loop ek baar bhi nahi chalega aur kuch print nahi
 *    hoga.
 * 5. Bade n par a int overflow kar sakta hai; badi series ke liye long use karna chahiye.
 * 6. Time Complexity: O(n), har term ek baar print hota hai. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is an arithmetic progression?
 * Ans. An arithmetic progression is a sequence where each term increases by a fixed common
 *      difference. Here the first term is 2 and the difference is 3.
 *
 * Q2. What is the formula for the nth term of an AP?
 * Ans. The nth term is a + (n - 1) multiplied by d, where a is the first term and d is the
 *      common difference.
 *
 * Q3. Why do we print before updating a in the loop?
 * Ans. Because the first term must be printed as it is. If we update first, the series
 *      would start from 5 instead of 2.
 *
 * Q4. What happens if n is zero or negative?
 * Ans. The loop condition fails immediately, so nothing is printed.
 *
 * Q5. What is the time complexity of printing n terms?
 * Ans. It is O(n), because the loop runs once for each term, and the space complexity is
 *      O(1).
 */
