package If_else;

import java.util.Scanner;

// Mentor notes: Ye program teen sides se check karta hai ki valid triangle ban sakta hai ya
// nahi. Rule: koi bhi do sides ka sum teesri side se bada hona chahiye. (Class name me
// Tringle spelling original hi rakhi hai.)
public class SidesOfATringle {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter First Side: ");
        int a;
        a = input.nextInt();
        System.out.print("Enter 2nd Side: ");
        int b;
        b = input.nextInt();
        System.out.print("Enter 3rd Side: ");
        int c;
        // Teeno sides a, b, c user se li.
        c = input.nextInt();
        // Triangle inequality: har do sides ka sum teesri se bada hona chahiye, teeno checks true.
        if(a+b>c && b+c>a && c+a>b)System.out.print("valid Tringle");
        else System.out.print("Invalid Tringle");
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Triangle inequality theorem: triangle tabhi banega jab har do sides ka sum teesri side
 *    se strictly bada ho. Barabar hone par teeno points ek line me aa jayenge, triangle
 *    nahi banega.
 * 2. Teeno conditions && se judi hain kyunki teeno ka true hona zaroori hai; ek bhi false
 *    ho to triangle invalid hai.
 * 3. Edge case: negative ya zero side par bhi ye check aam taur par fail ho jayega, lekin
 *    alag se positivity check lagana aur saaf hota hai.
 * 4. Overflow edge case: a aur b bahut bade hon to a + b int overflow karke negative ho
 *    sakta hai. Bade inputs ke liye long use karna chahiye.
 * 5. Valid triangle ke baad type bhi bata sakte hain: teeno sides barabar = equilateral, do
 *    barabar = isosceles, teeno alag = scalene.
 * 6. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the condition for a valid triangle?
 * Ans. The sum of any two sides must be greater than the third side. This is called the
 *      triangle inequality theorem.
 *
 * Q2. Why must the sum be strictly greater, not greater than or equal?
 * Ans. If the sum equals the third side, the three points fall on a straight line and no
 *      triangle is formed. That is a degenerate triangle.
 *
 * Q3. Why are all three conditions joined with &&?
 * Ans. Because all three must hold true together. If even one fails, the triangle is
 *      invalid.
 *
 * Q4. How would you find the type of triangle after validating it?
 * Ans. If all sides are equal it is equilateral, if two are equal it is isosceles, and if
 *      all are different it is scalene.
 *
 * Q5. What overflow problem can occur in this check?
 * Ans. If a and b are very large, a + b can overflow the int range and become negative.
 *      Using long avoids this.
 */
