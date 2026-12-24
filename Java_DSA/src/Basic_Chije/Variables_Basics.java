package Basic_Chije;

/*
 * MENTOR ANALYSIS (Hinglish):
 * Variable banana seekhna hai — do tareeke dikhaye hain: ek hi line me declare +
 * value dena (int x = 5), aur pehle declare karke baad me value dena (int y; y = 20).
 * Neeche naming rules bhi likhe hain, interview me seedha poochhe jate hain.
 * Note: upar SQLOutput import unused hai — warning aayegi, error nahi.
 */

import java.sql.SQLOutput; // ye import use hi nahi ho raha — hatana chahiye, par error nahi dega

public class Variables_Basics {
    static void main() { // entry point (Java 25 relaxed style)
        int x = 5; // declaration + initialization ek saath
        System.out.println(x); // print: 5
        int y; // sirf declaration — abhi y me koi value nahi hai
        y  = 20; // ab value assign ki
        System.out.println(y); // print: 20
    }
}

/* Rules
   1 Variables can start from alphabet or _ or $
   2 Special characters except _ and $ are not allowed
   4 Blanks, Commas not allowed
   3 Keywords not allowed
 */

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. Declaration vs initialization: int y; sirf variable banata hai, int y = 20;
 *    banata bhi hai aur value bhi deta hai. Local variable ko bina value diye
 *    use karne par compile error aata hai ("variable might not have been initialized").
 *    Class ke fields ko default value milti hai (int ko 0), local ko nahi.
 * 2. Naming rules (upar wale Rules ka sahi matlab): naam letter, _ ya $ se shuru
 *    ho sakta hai, digit se nahi. Beech me letters, digits, _ , $ chal sakte hain,
 *    lekin space, comma, hyphen jaise special characters nahi. Java keywords
 *    (int, class, public) naam nahi ban sakte.
 * 3. Convention vs rule: $ naam me allowed hai lekin use karna bad practice hai
 *    (wo generated code ke liye hota hai). Variable naam camelCase me rakho —
 *    jaise totalMarks, studentName. Class ka naam PascalCase hota hai.
 * 4. Java case-sensitive hai: x, X aur x1 teeno alag variables hain.
 * 5. Unused import (SQLOutput) sirf warning deta hai, program chal jata hai —
 *    lekin saaf code ke liye unused imports hata dene chahiye. IntelliJ me
 *    Ctrl+Alt+O se optimize imports ho jata hai.
 * 6. int 4 bytes ka hota hai, range lagbhag -2.1 arab se +2.1 arab. Usse badi
 *    value ke liye long, decimal ke liye double/float use hota hai.
 * 7. Complexity: O(1) time, O(1) space.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. What is the difference between declaration and initialization?
 * A1. Declaration creates the variable with its type and name, like int y.
 *     Initialization assigns it a value, like y = 20. Both can be done together
 *     as int y = 20.
 *
 * Q2. What are the rules for naming a variable in Java?
 * A2. The name must start with a letter, underscore or dollar sign, cannot
 *     contain spaces or special characters other than underscore and dollar,
 *     cannot be a Java keyword, and it is case-sensitive.
 *
 * Q3. What happens if you use a local variable before assigning a value?
 * A3. The compiler gives an error saying the variable might not have been
 *     initialized. Local variables do not get default values, unlike class fields.
 *
 * Q4. What is the default value of an int field in a class?
 * A4. Zero. Instance and static variables get default values automatically —
 *     0 for numeric types, false for boolean, and null for objects.
 *
 * Q5. What naming convention is followed for variables and classes?
 * A5. Variables and methods use camelCase, like totalMarks, while class names
 *     use PascalCase, like VariablesBasics. Constants use uppercase with
 *     underscores, like MAX_VALUE.
 */
