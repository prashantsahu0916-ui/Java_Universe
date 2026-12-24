package Opps_02.first10;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye dusre package (first09) ki MyMath09 class import karke Scanner se 5 numbers ka sum nikalta hai.
 */

import Opps_02.first09.MyMath09;

import java.util.Scanner;

public class UseMyMath10 {
    public static void main(String[] args) {
        int []arr = new int[5]; // fixed size 5
        Scanner sc = new Scanner(System.in);
        for(int i =0; i<arr.length;i++){
            System.out.println("Enter number:");
            arr[i] = sc.nextInt();
        }
        MyMath09 obj = new MyMath09();
        int ans;
        ans = obj.sum(arr); // array pass kiya, sum wapas mila
        System.out.println("The sum is: " + ans);
    }
}

/*
IMPORTANT CONCEPTS:
- import Opps_02.first09.MyMath09 zaroori hai kyunki class dusre package me hai; same package hoti to import nahi chahiye tha.
- Scanner System.in se input leta hai; nextInt() galat input (jaise text) par InputMismatchException dega.
- Scanner close nahi kiya gaya - chhote program me chalega, lekin achhi practice hai close karna (System.in band ho jata hai, dhyan se).
- Array size fixed 5 hai; user se size lekar dynamic bhi bana sakte hain.
- Complexity O(n) input + O(n) sum = O(n).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Why is the import statement needed here?
A1. Because MyMath09 is in a different package, first09, so it must be imported to be used.
Q2. What does Scanner.nextInt() do on invalid input?
A2. It throws InputMismatchException if the input is not a valid integer.
Q3. Is the array copied when passed to sum?
A3. No, only the reference is passed, so both refer to the same array.
Q4. Why should Scanner be closed?
A4. To release the underlying resource, although closing a Scanner on System.in also closes System.in itself.
*/
