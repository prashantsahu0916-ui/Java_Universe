package If_else;

import java.util.Scanner;

// Mentor notes: Ye program teen numbers me se sabse bada number print karta hai. Do tarike
// dikhaye hain: pehle else-if ladder, phir nested if-else. (Class name me Tree likha hai,
// matlab Three hai.)
public class GreatestOfTree
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first number  : ");
        int a=sc.nextInt();
        System.out.print("Enter the second number  : ");
        int b=sc.nextInt();
        System.out.print("Enter the third number  : ");
        // Teeno numbers user se liye: a, b aur c.
        int c=sc.nextInt();

        // a dono se bada ya barabar hai to a hi greatest hai.
        if(a>=b && a>=c)System.out.println(a);
        else if(b>=a && b>=c)System.out.println(b);
        else if(c>=a && c>=b)System.out.println(c);

        // Dusra tarika: if ke andar if, pehle a vs b, phir winner vs c.
        //Nested if else
        if(a>=b) {
            if (a >= c)
                System.out.println(a);
            else
                System.out.println(c);
        }
        else {
            if (b >= c)
                System.out.println(b);
            else
                System.out.println(c);
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. else-if ladder me conditions upar se neeche check hoti hain aur pehli true condition
 *    wala block chal kar baaki skip ho jate hain.
 * 2. >= use karne se equal numbers bhi sahi handle hote hain; teeno barabar hon to pehli
 *    condition true hogi aur a print hoga.
 * 3. Nested if-else me ek if ke andar dusra if hota hai. Yahan pehle a aur b compare hote
 *    hain, phir bade wale ko c se compare karte hain, isliye hamesha sirf 2 comparisons
 *    lagte hain.
 * 4. Else-if wale tarike me worst case me zyada comparisons lag sakte hain kyunki har
 *    condition me do checks hain, lekin teen numbers ke liye ye negligible hai.
 * 5. Java me Math.max(a, Math.max(b, c)) se bhi ek line me greatest mil jata hai.
 * 6. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the greatest of three numbers?
 * Ans. I compare each number with the other two using &&, or I use nested if-else: first
 *      compare a and b, then compare the bigger one with c.
 *
 * Q2. Why do we use >= instead of > here?
 * Ans. Using >= handles equal numbers correctly, so if two numbers are equal and largest,
 *      one of them is still printed.
 *
 * Q3. What is a nested if-else?
 * Ans. A nested if-else is an if-else statement written inside another if or else block,
 *      used when a decision depends on a previous decision.
 *
 * Q4. How does an else-if ladder execute?
 * Ans. Conditions are checked from top to bottom, the first true block executes, and the
 *      remaining conditions are skipped.
 *
 * Q5. Is there a shorter way using a library method?
 * Ans. Yes, Math.max(a, Math.max(b, c)) returns the greatest of the three numbers in one
 *      line.
 */
