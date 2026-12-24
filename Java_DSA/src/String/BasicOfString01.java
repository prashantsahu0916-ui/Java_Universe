package String;
// Mentor analysis: Ye program String banana aur Scanner se input lena sikhata hai. nextLine() poori line (spaces ke saath) leta hai, jabki next() sirf pehla word leta hai.

import java.util.Scanner;

public class BasicOfString01 {
    public static void main(String [] args) {
    //    char[] arr = {'a','b','c','d','e'};
//        for(char ele : arr){
//            System.out.print(ele);

        String str1 = "abc";  // String literal se string banayi
        String x = "Prashant Brother";
        //syntax

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the string");
        String s = scan.nextLine();  // nextLine poori line lega, spaces ke saath
        System.out.println(s); // space sab print ho jayega

        String t;
        System.out.println("Enter the string");
        t = scan.next();  // next sirf pehla word lega
        System.out.println(t); // space bala print nahi hoga

        //input

    }

}

/*
 * IMPORTANT CONCEPTS
 * 1. String Java me ek class hai, primitive type nahi; string literal double quotes me likha jata hai.
 * 2. nextLine() space ke saath poori line padhta hai, next() space par ruk jata hai aur sirf ek token/word leta hai.
 * 3. next() ke baad nextLine() use karne par bacha hua newline consume karne ke liye ek extra nextLine() lagana pad sakta hai — ye common bug hai.
 * 4. String immutable hoti hai: ek baar banne ke baad uski value change nahi hoti, har change par nayi string banti hai.
 * 5. Scanner input lena O(n) hai jahan n input ki length hai; string store karne me O(n) space lagta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the difference between next() and nextLine()?
 * Ans. next() reads only one word up to a space, while nextLine() reads the complete line including spaces.
 *
 * Q2. Is String a primitive type in Java?
 * Ans. No, String is a class in java.lang package, and strings are objects.
 *
 * Q3. What is string immutability?
 * Ans. Once a String object is created, its value cannot be changed; any modification creates a new String object.
 *
 * Q4. What problem occurs when nextLine() is used after nextInt()?
 * Ans. nextInt() leaves the newline character in the buffer, so the next nextLine() reads that empty newline; we add an extra nextLine() to consume it.
 */
