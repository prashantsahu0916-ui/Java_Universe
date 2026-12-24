package Methods;

import java.util.Scanner;

// Mentor notes: Ye program user se 3 numbers leta hai aur Math.max ko
// nested (ek ke andar dusra) use karke teeno me se sabse bada number print
// karta hai, kyunki Math.max ek baar me sirf 2 numbers compare karta hai.
public class MaxOf3Number_03 {
    public static void main(String[] args) {
        // Keyboard se input lene ke liye Scanner banaya.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number first: ");
        int a = input.nextInt();
        System.out.print("Enter a number second: ");
        int b = input.nextInt();
        System.out.print("Enter a number third: ");
        int c = input.nextInt();
        // Pehle a aur b ka max, phir us result aur c ka max.
        System.out.print(Math.max(Math.max(a, b), c));     //ek sath theeno nahi honge bsdk

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Math.max() sirf 2 arguments leta hai. Teen numbers ka max nikalne ke
 *    liye use nested karte hain: Math.max(Math.max(a, b), c).
 *    Pehle andar wala max(a,b) solve hota hai, phir bahar wala us result ko
 *    c se compare karta hai.
 * 2. Yahi pattern kitne bhi numbers par lag sakta hai:
 *    Math.max(Math.max(Math.max(a,b),c),d) chaar numbers ke liye.
 * 3. Scanner System.in se keyboard input padhta hai aur nextInt() ek int
 *    value deta hai. Agar user number ki jagah text de de to
 *    InputMismatchException aayega, program crash ho jayega.
 * 4. Edge case: agar do ya teeno numbers barabar hain to wahi barabar value
 *    max ke roop me print hogi; koi error nahi aayega.
 * 5. Achhi practice hai kaam khatam hone par input.close() karna, taaki
 *    resource free ho jaye. Is code me Scanner close nahi kiya gaya hai.
 * 6. Time Complexity: O(1), sirf 2 comparisons hote hain.
 *    Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the maximum of three numbers using Math.max()?
 * Ans. Since Math.max() takes only two arguments, we nest it like
 *      Math.max(Math.max(a, b), c), where the inner call compares a and b
 *      and the outer call compares that result with c.
 *
 * Q2. What is the Scanner class used for?
 * Ans. The Scanner class is used to read input from the user, for example
 *      from the keyboard using System.in.
 *
 * Q3. What happens if the user enters text instead of a number for nextInt()?
 * Ans. The program throws an InputMismatchException because nextInt()
 *      expects an integer value.
 *
 * Q4. In which package is the Scanner class present?
 * Ans. The Scanner class is present in the java.util package, so we import
 *      it using import java.util.Scanner.
 *
 * Q5. What is the time complexity of finding the maximum of three numbers?
 * Ans. The time complexity is O(1) because only a fixed number of
 *      comparisons are performed.
 */
