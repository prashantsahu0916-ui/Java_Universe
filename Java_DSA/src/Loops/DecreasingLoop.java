package Loops;

// Mentor notes: Ye program decreasing (ulta) loop dikhata hai: 10 se 0 tak countdown print
// hota hai.
public class DecreasingLoop {
    public static void main(String[] args) {
        // Countdown 10 se shuru hoga.
        int n=10;
        // i har baar 1 kam hota hai (i--), jab tak i 0 ya usse bada hai.
        for(int i=n; i>=0; i--){
            System.out.println(i);
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Decreasing loop me initialization badi value se, condition i >= 0, aur update i-- hota
 *    hai. Teeno ka direction match hona chahiye.
 * 2. i >= 0 ki wajah se 0 bhi print hota hai, total 11 numbers (10 se 0 tak). Agar i > 0
 *    hota to 0 print nahi hota.
 * 3. Galti jo infinite loop banati hai: decreasing loop me galti se i++ likh dena, kyunki
 *    condition kabhi false nahi hogi (overflow tak chalega).
 * 4. i-- post-decrement hai: pehle value use hoti hai, phir 1 kam hota hai. Loop update me
 *    i-- aur --i dono ka result ek jaisa hota hai.
 * 5. Time Complexity: O(n), yahan 11 iterations. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you write a decreasing for loop?
 * Ans. Start from the higher value, keep the condition as i >= end value, and decrease i by
 *      one in each iteration using i--.
 *
 * Q2. How many numbers does this program print?
 * Ans. It prints 11 numbers, from 10 down to 0, because both 10 and 0 are included.
 *
 * Q3. What mistake causes an infinite loop in a decreasing loop?
 * Ans. Writing i++ instead of i--, because then the condition i >= 0 never becomes false.
 *
 * Q4. What is the difference between i-- and --i?
 * Ans. i-- uses the current value first and then decreases it, while --i decreases first
 *      and then uses the value. In a loop update, both behave the same.
 *
 * Q5. What is the time complexity of this loop?
 * Ans. It is O(n), where n is the number of iterations.
 */
