package ExceptionHandaling03.Basics01;

// Mentor analysis (Hinglish): Pichli file ka solution - division try-catch me hai, b=0 par bhi sum print hoga.
// Sirf risky line try me hai, baaki code normal chalega.

import java.util.Scanner;

public class DividAndSum02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a , b;
        System.out.println("Enter the first number");
        a = sc.nextInt();
        System.out.println("Enter the second number");
        b = sc.nextInt();
        // Mentor: risky code try me rakho
        try {
            int c = a / b;
            System.out.println("div is :" + c);
        }
        // Mentor: sirf ArithmeticException pakda jayega, baaki exceptions nahi
        catch (ArithmeticException e) {
            System.out.println("Please don't enter 0 as demoninator");
        }
        // Mentor: catch ke baad flow yahan aata hai, isliye sum hamesha print hoga
        int d = a + b;
        System.out.println("sum is :" + d);
    }
}

/*
IMPORTANT CONCEPTS:
- Try-catch flow: exception aate hi try ki bachi lines skip, matching catch chalta hai, phir program catch ke baad se normal continue hota hai.
- Specific exception catch karna achhi practice hai - galti ki wajah clear rehti hai. Yahan InputMismatchException handle nahi hai, letter input par crash hoga.
- Catch me sirf message print hai; real code me logging/retry/user ko dobara input ka mauka dena chahiye. Exception object e yahan use nahi hua.
- Sum try ke bahar hai isliye dono case (success/failure) me print hota hai - yeh design jaan-bujh kar hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is the purpose of try-catch?
A1. To handle runtime errors gracefully so the program can continue instead of crashing.
Q2. Which statements execute after a catch block finishes?
A2. Execution continues with the statements after the try-catch, here the sum calculation.
Q3. Why catch ArithmeticException specifically instead of Exception?
A3. Specific catches make the cause clear and avoid hiding unrelated bugs.
Q4. What if the user enters a letter instead of a number?
A4. nextInt throws InputMismatchException, which is not caught here, so the program would still crash.
Q5. Can a try block exist without catch?
A5. Yes, with a finally block, but try alone without catch or finally is a compile error.
*/
