package Loops;

// Mentor notes: Ye program do-while loop dikhata hai: pehle body chalti hai, phir condition
// check hoti hai. 0 se 10 tak print hota hai.
public class DoWhile {
    public static void main(String[] args) {
        int i = 0;
        // Do-while me body pehle chalti hai, condition baad me check hoti hai.
        do {
            System.out.println(i);
            i++;
        // Condition true hai to body dobara chalegi. Dhyan do, while ke baad semicolon lagta hai.
        }    while(i<=10);

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Do-while ki khaasiyat: body kam se kam ek baar zaroor chalti hai, chahe condition
 *    pehle se false ho. While/for me condition pehle check hoti hai, isliye body zero baar
 *    bhi chal sakti hai.
 * 2. Yahan i = 0 se shuru hokar 10 tak print hota hai, total 11 numbers. i = 11 hone par
 *    condition false aur loop band.
 * 3. Do-while ke while(...) ke baad semicolon lagana zaroori hai, ye aam galti hai bhool
 *    jana.
 * 4. Real use: menu-driven program ya input validation, jahan pehle ek baar poochna hi
 *    padta hai, phir condition dekh kar repeat karte hain.
 * 5. Time Complexity: O(n), yahan 11 iterations. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the difference between while and do-while loops?
 * Ans. In a while loop the condition is checked first, so the body may not run at all. In a
 *      do-while loop the body runs first and the condition is checked after, so the body
 *      runs at least once.
 *
 * Q2. How many times does this loop print?
 * Ans. It prints 11 times, from 0 to 10 inclusive.
 *
 * Q3. Where is a do-while loop useful in real programs?
 * Ans. It is useful for menus and input validation, where we must show or ask at least once
 *      and then repeat based on the user's choice.
 *
 * Q4. What punctuation is special in a do-while loop?
 * Ans. A semicolon is required after the while condition at the end of a do-while loop.
 *
 * Q5. What is the time complexity of this loop?
 * Ans. It is O(n), proportional to the number of iterations.
 */
