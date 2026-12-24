package If_else;

import java.util.Scanner;

// Mentor notes: Ye program ternary operator ka result seedha ek variable me store karta
// hai: number non-negative hai to 100, warna 0.
public class TernaryInVariable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // User se number liya (prompt nahi hai, seedha input lega).
        int num = input.nextInt();

        // Ternary: condition true to 100, false to 0, result variable me store.
        int prasun = (num>=0) ? 100 : 0;
       System.out.println(prasun);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Ternary operator ka format hai: condition ? valueIfTrue : valueIfFalse. Ye ek
 *    expression hai, isliye iska result variable me store kar sakte hain, jabki if-else ek
 *    statement hai.
 * 2. Dono values (100 aur 0) int hain, isliye result int variable me store ho raha hai.
 *    Dono branches ke type compatible hone chahiye.
 * 3. Ternary chhoti condition ke liye code short aur readable banata hai, lekin nested
 *    ternary (ternary ke andar ternary) readability kharab kar deta hai.
 * 4. num = 0 par condition num >= 0 true hai, isliye 100 print hoga.
 * 5. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the ternary operator in Java?
 * Ans. It is a conditional operator written as condition ? valueIfTrue : valueIfFalse. It
 *      returns one of the two values based on the condition.
 *
 * Q2. How is the ternary operator different from if-else?
 * Ans. The ternary operator is an expression, so its result can be stored in a variable or
 *      printed directly. If-else is a statement used to execute blocks of code.
 *
 * Q3. What will this program print for num = 0 and num = -5?
 * Ans. For 0 the condition num >= 0 is true, so it prints 100. For -5 it is false, so it
 *      prints 0.
 *
 * Q4. When should we avoid the ternary operator?
 * Ans. We should avoid nested ternary operators because they make the code hard to read. A
 *      simple if-else is clearer in complex cases.
 *
 * Q5. Can the two values in a ternary be of different types?
 * Ans. They should be compatible types. Java decides the result type from both branches,
 *      and incompatible types cause a compile-time error.
 */
