package Opps_02.first02;

// Mentor analysis (Hinglish): Is baar values hardcoded nahi, Scanner se user input lekar object me bhari gayi hain.
// Input ka order aur type match karna zaroori hai.

import java.util.Scanner;

public class UseStudent02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the roll no:");
        // Mentor: nextInt sirf number padhega, letter par InputMismatchException
        int roll = sc.nextInt();
        System.out.println("Enter the student name:");
       // Mentor: next() ek word padhta hai - space wala pura naam kat jayega
       String name = sc.next();
       System.out.println("Enter the student percent:");
        double p = sc.nextDouble();
        // Mentor: input ke baad object bana aur setter se values gayi
        Student02 s = new Student02();
        s.setStudet(roll, name, p);
        s.showStudent();
    }

}

/*
IMPORTANT CONCEPTS:
- sc.next() sirf ek token (word) leta hai; 'Prashant Sahu' doge to sirf 'Prashant' jayega aur bacha hua 'Sahu' next input ko bigaad sakta hai. Pure naam ke liye nextLine() chahiye.
- nextInt/nextDouble ke baad nextLine use karo to bacha hua newline consume karna padta hai - classic Scanner pitfall.
- Galat type input par InputMismatchException, koi try-catch nahi hai. Locale ke hisaab se decimal point/comma bhi issue kar sakta hai.
- Pehle input lekar phir object banana ya pehle object - dono chalte hain; yahan setter ek saath teeno values leta hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Difference between next() and nextLine()?
A1. next reads one token up to whitespace; nextLine reads the entire line including spaces.
Q2. What is the Scanner newline pitfall?
A2. After nextInt, the Enter newline remains in the buffer, so a following nextLine returns empty unless consumed first.
Q3. What exception occurs on wrong input type?
A3. InputMismatchException from Scanner methods like nextInt.
Q4. Why pass values through a setter instead of direct fields?
A4. Fields are private for encapsulation; the setter is the controlled entry point.
Q5. How would you accept a full name with spaces?
A5. Use nextLine and handle the leftover newline after numeric input.
*/
