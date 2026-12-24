package Loops;

// Mentor notes: Ye program continue statement dikhata hai: i = 5 par 'Good Morning' skip ho
// jata hai, lekin loop chalta rehta hai.
public class Continue {
    public static void main(String[] args) {
        // i 0 se 9 tak chalega.
        for(int i=0; i<10; i++){
            System.out.println(i);
            // i = 5 par is iteration ka bacha hua code skip, seedha next iteration (i++) par jao.
            if(i==5) continue;
            System.out.println("Good Morning");
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. continue current iteration ka bacha hua code skip karke loop ko next iteration par le
 *    jata hai. Loop khatm nahi hota.
 * 2. break aur continue me farak: break poora loop khatm kar deta hai, continue sirf ek
 *    iteration skip karta hai.
 * 3. Yahan i pehle print hota hai, phir continue check hota hai. Isliye 5 print hoga lekin
 *    uske baad 'Good Morning' print nahi hoga. Baaki har number ke saath dono print honge.
 * 4. For loop me continue ke baad bhi update part (i++) chalta hai, isliye infinite loop
 *    nahi banta. While loop me continue se pehle update na ho to infinite loop ban sakta
 *    hai.
 * 5. Time Complexity: O(n), yahan 10 iterations. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What does the continue statement do?
 * Ans. Continue skips the remaining code of the current iteration and moves the loop to the
 *      next iteration.
 *
 * Q2. What is the difference between break and continue?
 * Ans. Break terminates the whole loop, while continue only skips the current iteration and
 *      the loop keeps running.
 *
 * Q3. What is the output pattern of this program?
 * Ans. It prints numbers 0 to 9, each followed by Good Morning, except 5, after which Good
 *      Morning is skipped because of continue.
 *
 * Q4. Why does continue not cause an infinite loop in a for loop?
 * Ans. Because the update part of the for loop, i++, still runs after continue, so i keeps
 *      increasing.
 *
 * Q5. Where can continue cause an infinite loop?
 * Ans. In a while loop, if the update statement is placed after continue, it gets skipped
 *      and the condition never changes, causing an infinite loop.
 */
