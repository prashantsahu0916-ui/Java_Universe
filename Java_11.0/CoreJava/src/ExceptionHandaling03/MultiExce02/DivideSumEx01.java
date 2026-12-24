package ExceptionHandaling03.MultiExce02;

// Mentor analysis (Hinglish): Multiple catch blocks - Arithmetic aur InputMismatch alag-alag handle hue hain.
// Input bhi try ke andar hai taaki galat input bhi pakda jaye.

import java.util.InputMismatchException;
import java.util.Scanner;

public class DivideSumEx01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Mentor: a,b try ke bahar declare hue taaki sum me use ho sakein (scope)
        int a = 0 ,  b=0;
        try {
            System.out.println("Enter the first number");
            a = sc.nextInt();
            System.out.println("Enter the second number");
            b = sc.nextInt();
            int c = a / b;
            System.out.println("div is :" + c);
        }
        catch (ArithmeticException e) {
            System.out.println("Demoninator must not be 0 ");
        }
        // Mentor: dusra catch - pehla match hi chalega, dono nahi
        catch (InputMismatchException e) {
            System.out.println("Input digit only  ");
            // Mentor: galat input par program band; 0 status matlab normal exit
            System.exit(0);
        }



        int d = a + b;
        System.out.println("sum is :" + d);
    }
}

/*
IMPORTANT CONCEPTS:
- Ek try ke saath multiple catch ho sakte hain; jo exception aaya, sirf usi ka matching catch chalta hai. Order: specific pehle, general (Exception) sabse baad me, warna compile error (unreachable catch).
- a aur b ko 0 se initialize karke try ke bahar rakha hai taaki exception ke baad bhi sum line compile/run ho - scope ka important point.
- InputMismatch par System.exit(0) hai isliye sum print nahi hota, lekin Arithmetic case me sum print hoga (a+0). Exit code 0 technically 'success' hai; error ke liye non-zero behtar hota.
- Scanner me galat token reh jata hai - retry loop lagao to pehle sc.next() se woh token consume karna padega, warna infinite loop.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Can one try block have multiple catch blocks?
A1. Yes, each catch handles a different exception type, and only the first matching one executes.
Q2. What is the correct order of catch blocks?
A2. Subclass exceptions first and superclass later; otherwise the later catch becomes unreachable and compilation fails.
Q3. Why are a and b declared outside the try block?
A3. So they remain in scope for the sum statement after the try-catch.
Q4. What does System.exit(0) do?
A4. It terminates the JVM immediately; 0 conventionally means normal termination.
Q5. Are ArithmeticException and InputMismatchException related?
A5. Both are unchecked RuntimeExceptions but from different branches, so they need separate catches or a common parent.
*/
