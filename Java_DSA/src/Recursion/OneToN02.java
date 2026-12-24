package Recursion;

// Mentor analysis: Ye recursion se 1 se n tak print karta hai; active method pehle print(n-1) call karta hai, isliye numbers ascending order me aate hain.

import java.util.Scanner;

public class OneToN02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
//        print(1, n);
        // Method 2 wala recursive print call kiya.
        print(n);

    }
//    public static void print(int a, int n) {
//        if (a>n) {
//            return;
//
//        }
//        System.out.println(a);
//        print(a+1, n);
//  }
    // method 2
public static void print(int n){
        // Base case: 0 par ruk jao, kuch print nahi karna.
        if(n==0){
            return;
        }
        // Pehle chhoti problem solve karo...
        print(n-1);
        // ...phir current number print karo, isliye order 1 se n hota hai.
        System.out.println(n);
}

}

/*
 * IMPORTANT CONCEPTS
 * 1. Comment wala method 1 parameter a ko badhata hai aur print pehle karta hai; active method 2 print ko recursive call ke baad rakhta hai.
 * 2. Print call ke baad ho to output ascending (1..n) aata hai; print call se pehle ho to descending (n..1) aata hai. Ye recursion ka sabse important order concept hai.
 * 3. Base case n == 0 hai. Negative n par base case kabhi nahi milega aur StackOverflowError aayega.
 * 4. Time O(n) hai aur call stack ki wajah se space bhi O(n) hai; loop wala version O(1) extra space lega.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does this program print from 1 to n using recursion?
 * Ans. It first calls print for n minus one and prints n after the call returns, so smaller numbers are printed first.
 *
 * Q2. What changes if print is placed before the recursive call?
 * Ans. The order reverses and numbers print from n down to 1.
 *
 * Q3. What is the base case here?
 * Ans. The base case is n equal to zero, where the method returns without printing.
 *
 * Q4. What are the time and space complexities?
 * Ans. Both are O(n) because there are n calls stored on the stack.
 *
 */
