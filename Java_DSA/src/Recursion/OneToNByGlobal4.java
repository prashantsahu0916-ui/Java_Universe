package Recursion;

// Mentor analysis: Ye static variable n ki madad se recursion se 1 se n tak print karta hai; current value x parameter se aage badhti hai.

import java.util.Scanner;

public class OneToNByGlobal4 {
    // n static hai, isliye print method use bina parameter ke dekh sakta hai.
    static int n;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        n = input.nextInt();
        // Printing 1 se shuru karo.
        print(1);

    }
    static void print(int x){
        // Base case: x n se aage gaya to ruk jao.
        if(x>n) return;
        // Pehle current number print karo...
        System.out.println(x);
        // ...phir agle number ke liye recursive call.
        print(x+1);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Yahan print pehle aur recursive call baad me hai, isliye output ascending 1..n aata hai.
 * 2. n static/global hai isliye har call ko n pass nahi karna padta; lekin global state code ko kam reusable banata hai, parameter wala version zyada saaf hota hai.
 * 3. Base case x > n hai, isliye negative ya zero n par kuch print nahi hoga aur program safely ruk jayega.
 * 4. Time O(n), stack space O(n). Bahut bade n par StackOverflowError aa sakta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does this recursive printing work?
 * Ans. It prints the current value x and then calls itself with x plus one until x becomes greater than n.
 *
 * Q2. Why is n declared static here?
 * Ans. It is static so the print method can access it without receiving it as a parameter.
 *
 * Q3. What is the base case?
 * Ans. The base case is x greater than n, where the method simply returns.
 *
 * Q4. What is a drawback of using a global variable here?
 * Ans. It makes the method depend on shared state, so the code is less reusable and harder to test.
 *
 */
