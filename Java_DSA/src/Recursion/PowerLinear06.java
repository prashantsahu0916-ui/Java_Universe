package Recursion;

// Mentor analysis: Ye fast exponentiation se a^b nikalta hai: exponent ko aadha karke power calculate karta hai, isliye linear method se tez hai.

import java.util.Scanner;

public class PowerLinear06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a base: ");
        int a = input.nextInt();
        System.out.print("Enter a exponent: ");
        int b = input.nextInt();
        System.out.print(a+" raised to the power of "+b+" = "+pow(a,b));
    }
//    public static int pow(int a,int b){
//        if(b==0) return 1;               // TC = O(b)
//        return a*pow(a,b-1);
//    }

    // another method
    public static int pow(int a,int b){
        // Base case: kisi bhi number ki power 0 = 1.
        if(b==0) return 1;
        // Aadhi power ek baar calculate karke reuse karo.
        int call = pow(a , b/2);            // TC = log(b)
        // Exponent even hai: (a^(b/2))^2.
        if(b%2==0) return call*call;
        // Exponent odd hai: ek extra a multiply karo.
        else return a*call*call;
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Comment wala linear method har step me exponent 1 kam karta hai: O(b) time.
 * 2. Active method exponent aadha karta hai, isliye time O(log b) aur stack space O(log b) hai.
 * 3. call variable me aadhi power store karna zaroori hai; pow(a,b/2) do baar call karne se fayda khatam ho jayega.
 * 4. Negative exponent par ye code sahi answer nahi dega kyunki result int hai aur logic non-negative exponent ke liye hai.
 * 5. Badi power par int overflow hoga; long ya BigInteger ya Math.pow (double) sochna padega.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does fast exponentiation work?
 * Ans. It halves the exponent in each call: for even b it squares a raised to b by two, and for odd b it multiplies one extra a.
 *
 * Q2. What is the time complexity of this method?
 * Ans. The time complexity is O(log b) because the exponent is halved in every recursive call.
 *
 * Q3. Why do we store the result in a variable called call?
 * Ans. Storing it avoids calculating the same half-power twice, which would destroy the logarithmic benefit.
 *
 * Q4. What is the base case?
 * Ans. When the exponent becomes zero, the method returns one.
 *
 */
