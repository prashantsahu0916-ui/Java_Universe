package ExceptionHandaling03.MultiExce02;

// Mentor analysis (Hinglish): Ek hi catch (Exception) sab runtime exceptions pakad leta hai - short par vague.
// Pichli file ke specific catches se compare karke dekho.

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExeptionClass03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0 ,  b=0;
        try {
            System.out.println("Enter the first number");
            a = sc.nextInt();
            System.out.println("Enter the second number");
            b = sc.nextInt();
            int c = a / b;
            System.out.println("div is :" + c);
        }
        // Mentor: parent class catch - Arithmetic + InputMismatch dono yahin aayenge
        catch (Exception e) {
            // Mentor: message generic hai, asal wajah pata nahi chalegi
            System.out.println("Something Exception");
        }
    }
}

/*
IMPORTANT CONCEPTS:
- Exception sab checked+runtime exceptions ki parent class hai (Error alag hai, woh catch nahi hoga). Ek catch se code chhota hota hai par diagnosis mushkil - kaunsi galti hui, pata nahi.
- Unused import InputMismatchException hai - compile error nahi, sirf warning/cleanliness issue. Class/file name me spelling 'Exeption' hai, rename nahi kiya gaya.
- Sum wali line is version me hai hi nahi, isliye exception ke baad kuch print nahi hota. e object use nahi hua - e.getMessage() ya printStackTrace() se detail milti.
- Best practice: pehle specific catches, last me general Exception as safety net.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What does catch (Exception e) catch?
A1. All exceptions that are subclasses of Exception, including runtime ones like ArithmeticException and InputMismatchException.
Q2. What is the drawback of catching generic Exception?
A2. You lose specific handling and clear diagnostics; unrelated bugs get hidden behind one message.
Q3. Does catch (Exception e) also catch Errors like OutOfMemoryError?
A3. No, Error is a separate branch under Throwable, not under Exception.
Q4. Where does Exception sit in the hierarchy?
A4. Throwable is the root; Exception and Error are its direct subclasses, and RuntimeException extends Exception.
Q5. How can you see the actual cause inside a generic catch?
A5. Use e.getMessage() for the message or e.printStackTrace() for the full trace during debugging.
*/
