package Recursion;

// Mentor analysis: Ye recursion se factorial nikalta hai: n! = n x (n-1)!, aur 0! = 1 base case hai.

import java.util.Scanner;

public class Factorial05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        // User se number input liya.
        int number = input.nextInt();
        System.out.println ( factorial(number));
    }
    public static int factorial(int number){
        // Base case: 0! = 1, recursion yahin rukta hai.
        if(number == 0) return 1;
       // Recursive case: n x (n-1)!
       return  number*factorial(number-1);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Recursion me badi problem ko chhoti same-type problem me toda jata hai; yahan factorial(n) factorial(n-1) par depend karta hai.
 * 2. Base case number == 0 hai. Base case na ho ya galat ho to infinite recursion aur StackOverflowError aayega.
 * 3. Negative number par ye code kabhi 0 tak nahi pahunchega, isliye stack overflow hoga; input validation hona chahiye.
 * 4. int overflow: 13! int range se bahar chala jata hai, bade n ke liye long ya BigInteger chahiye.
 * 5. Time O(n) aur call stack ki wajah se space bhi O(n) hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does recursive factorial work?
 * Ans. It uses the relation n factorial equals n multiplied by n minus one factorial, with zero factorial equal to one as the base case.
 *
 * Q2. What is a base case in recursion?
 * Ans. A base case is the condition where recursion stops and returns a direct answer without another recursive call.
 *
 * Q3. What happens for a negative input here?
 * Ans. The calls never reach zero, so recursion continues until a StackOverflowError occurs.
 *
 * Q4. What are the time and space complexities?
 * Ans. Both are O(n) because there are n calls and each call stays on the stack until it returns.
 *
 * Q5. When does int factorial overflow?
 * Ans. It overflows from 13 factorial onwards, so we should use long or BigInteger for larger values.
 *
 */
