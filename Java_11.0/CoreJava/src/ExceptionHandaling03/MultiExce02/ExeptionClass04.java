package ExceptionHandaling03.MultiExce02;

// Mentor analysis (Hinglish): Generic catch + e.getMessage() - array index wala exception bhi yahin pakda jayega.
// Teen risk ek try me: galat input, divide by zero, galat index.

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExeptionClass04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0 ,  b=0;
        // Mentor: valid index sirf 0 se 4 tak
        int [] arr = {1,2,3,4,5};
        try {
            System.out.println("Enter the first number");
            a = sc.nextInt();
            System.out.println("Enter the second number");
            b = sc.nextInt();
            int c = a / b;
            System.out.println("div is :" + c);
            System.out.println("enter the array index to acces array acces ");
            int i  = sc.nextInt();
            // Mentor: index 5 ya negative -> ArrayIndexOutOfBoundsException
            System.out.println(" element is : " + arr[i]);
        }
        // Mentor: teeno exceptions ka ek hi catch, message se pehchan hogi
        catch (Exception e) {
            System.out.println("Something Exception" + e.getMessage());
        }
    }
}

/*
IMPORTANT CONCEPTS:
- ArrayIndexOutOfBoundsException bhi unchecked hai; e.getMessage() usme kuch aisa dega 'Index 5 out of bounds for length 5' - generic catch me yahi clue hai.
- Ek bade try me sab rakhne se pehli galti par baaki steps skip ho jate hain - jaise division fail to index wala part chalega hi nahi. Chhote, alag try blocks zyada control dete hain.
- getMessage() kuch exceptions me null bhi ho sakta hai; debugging ke liye printStackTrace zyada reliable hai, production me logger use hota hai.
- Unused import InputMismatchException phir se hai. Bounds check (i>=0 && i<arr.length) exception se behtar preventive approach hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Which exception is thrown for an invalid array index?
A1. ArrayIndexOutOfBoundsException, an unchecked exception.
Q2. What does e.getMessage() return?
A2. A short description of the exception, for example the invalid index and array length; it can be null for some exceptions.
Q3. Why is one big try block not always good?
A3. The first failure skips all remaining steps, so independent operations cannot continue separately.
Q4. How can array access be made safe without try-catch?
A4. Validate the index against arr.length before accessing the element.
Q5. Difference between getMessage and printStackTrace?
A5. getMessage returns only the message string; printStackTrace prints the exception type, message and call stack.
*/
