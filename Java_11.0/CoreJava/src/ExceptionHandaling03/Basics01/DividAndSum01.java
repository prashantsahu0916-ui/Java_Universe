package ExceptionHandaling03.Basics01;

// Mentor analysis (Hinglish): Bina try-catch ke division - b=0 par program crash, sum wali line chalegi hi nahi.
// Yahi problem dikhana is file ka maksad hai, next file me solution hai.

import java.util.Scanner;

public class DividAndSum01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a , b;
        System.out.println("Enter the first number");
        a = sc.nextInt();
        System.out.println("Enter the second number");
        b = sc.nextInt();
        // if user gives 10 and 0 code terminate
        // Mentor: b=0 -> ArithmeticException, program yahin ruk jayega
        int c = a / b;
        System.out.println("div is :" + c);
        // 10 + 0 is possible but won't run
        // Mentor: exception ke baad yeh line unreachable ho jati hai (b=0 case me)
        int d = a + b;
        System.out.println("sum is :" + d);
    }
}

/*
IMPORTANT CONCEPTS:
- Integer division by zero par ArithmeticException (unchecked/runtime exception) aata hai; program abnormally terminate hota hai aur stack trace print hota hai.
- Exception ke baad ki lines execute nahi hoti - isliye sum print nahi hota chahe a+b valid ho. Yahi wajah hai try-catch ki zarurat padti hai.
- Note: double division by zero exception nahi deta, Infinity/NaN deta hai - sirf integer division throw karta hai.
- Input galat type ka ho (jaise letter) to nextInt() InputMismatchException dega, woh bhi yahan handle nahi hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What happens when an integer is divided by zero in Java?
A1. It throws ArithmeticException and the program terminates abnormally if not handled.
Q2. Is ArithmeticException checked or unchecked?
A2. It is unchecked, a subclass of RuntimeException, so the compiler does not force handling.
Q3. Does double division by zero also throw an exception?
A3. No, it produces Infinity or NaN following IEEE 754 rules.
Q4. What happens to statements after the throwing line?
A4. They are skipped; control leaves the method unless the exception is caught.
Q5. How can this program be fixed?
A5. Wrap the division in try-catch, or validate that the denominator is not zero before dividing.
*/
