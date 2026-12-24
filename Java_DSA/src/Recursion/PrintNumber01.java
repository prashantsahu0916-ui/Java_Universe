package Recursion;

// Mentor analysis: Ye file n se 1 tak print karne ke liye banayi gayi lagti hai, lekin print method me recursive call hi missing hai, isliye sirf n print hota hai.

import java.util.Scanner;

public class PrintNumber01 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        // Print method ko n ke saath call kiya.
        print(n);
    }
    public static void print(int n){
        // Base case taiyaar hai: 0 par rukna hai.
        if(n==0){
            return;
        }
        // Sirf current number print hota hai; recursive call missing hai.
        System.out.println(n);

    }
    //n to 1

}

/*
 * IMPORTANT CONCEPTS
 * 1. Bug: print(n) ke andar print(n-1) call hi nahi hai, isliye recursion shuru hi nahi hota aur sirf ek number print hota hai. Comment me likha 'n to 1' wala kaam adhoora hai.
 * 2. Sahi version me print ke baad print(n-1) call hota; tab output n, n-1, ..., 1 aata.
 * 3. Base case n == 0 pehle se likha hai, jo sahi recursive version ke liye zaroori hai.
 * 4. Current code ka time aur space O(1) hai; sahi recursive version ka time O(n) aur stack space O(n) hoga.
 * 5. Negative n par current code wahi negative number print kar dega.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Why does this program print only one number?
 * Ans. Because the print method has no recursive call, so it prints n once and returns.
 *
 * Q2. How would you print from n to 1 recursively?
 * Ans. I would print n first and then call the method with n minus one, stopping at zero.
 *
 * Q3. What is the role of the base case here?
 * Ans. The base case stops recursion when n reaches zero so that zero and negative numbers are not printed.
 *
 * Q4. What would be the complexity of the corrected version?
 * Ans. The time complexity would be O(n) and the stack space complexity would also be O(n).
 *
 */
