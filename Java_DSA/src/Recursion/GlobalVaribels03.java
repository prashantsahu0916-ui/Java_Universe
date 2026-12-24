package Recursion;

// Mentor analysis: Ye file static (global) variable aur local variable ke shadowing ko samjhati hai; isme recursion nahi hai.

public class GlobalVaribels03 {
    // Static variable: poori class ke liye ek hi copy.
    static int x = 0;
    public static void main(String[] args) {
        // fun() static x ko 10 kar dega.
        fun();
        System.out.println(x);
        // Local x ban gaya; ab is method me x matlab local wala.
        int x = 9;                         // if we have made local variable with the name as globel varible so than the local  varibel will be prioritice
        System.out.println(x);
    }
    public static void fun(){
        x = 10;
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. static variable class se juda hota hai, object se nahi, aur saare methods use share karte hain; isiliye use yahan global kaha gaya hai.
 * 2. fun() ne static x ko 10 kiya, isliye pehla print 10 aayega.
 * 3. main ke andar int x = 9 local variable hai jo static x ko shadow kar deta hai, isliye dusra print 9 aayega; static x ab bhi 10 hi hai.
 * 4. Local variable ko priority milti hai jab naam same ho; static ko access karna ho to ClassName.x likh sakte hain.
 * 5. Global/static state zyada use karne se code samajhna aur test karna mushkil hota hai, kyunki koi bhi method use badal sakta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is a static variable in Java?
 * Ans. A static variable belongs to the class rather than to any object, and all methods share the same copy.
 *
 * Q2. What is variable shadowing?
 * Ans. Shadowing happens when a local variable has the same name as a class variable, so the local one is used inside that scope.
 *
 * Q3. What will this program print?
 * Ans. It prints 10 first because fun changes the static variable, and then 9 because the local variable shadows it.
 *
 * Q4. How can we access the static variable when it is shadowed?
 * Ans. We can access it using the class name, for example GlobalVaribels03.x.
 *
 */
