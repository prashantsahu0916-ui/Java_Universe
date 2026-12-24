package Arrays;

// Mentor analysis: Shallow copy aur deep copy ka farq Arrays.copyOf se dikhaya gaya hai.

import java.util.Arrays;

public class ShallowCopyDeepCopy8 {
    public static void main(String[] args) {
        //Shallow copy
        int[] x= {1,2,3,4};
//        int[] y = x;
//        y[0] = 100;
//        System.out.println(y[0]); //chnage ho jayega

        //Deep copy
        // Naya array bana, values copy hui; ye deep copy hai 1D ke liye.
        int[] z = Arrays.copyOf(x,x.length);
        System.out.println(z[0]);
        // Copy badalne se original x nahi badlega.
        z[0]=10;          //yaha change nahi hoti
        System.out.println(z[0]);
        System.out.println(x[0]);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Shallow copy me sirf reference copy hota hai, dono ek hi array ko point karte hain.
 * 2. Deep copy me naya array banta hai, isliye ek ko badalne se dusra nahi badalta.
 * 3. Dhyaan do: 2D array me Arrays.copyOf sirf outer array copy karta hai, andar ki rows shared reh sakti hain.
 * 4. Copy Time: O(n). Space: O(n) naye array ke liye.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is a shallow copy?
 * Ans. A shallow copy copies the reference, so both variables point to the same object.
 *
 * Q2. What is a deep copy?
 * Ans. A deep copy creates a new object with copied values, so changes do not affect the original.
 *
 * Q3. What does Arrays.copyOf do?
 * Ans. It creates a new array of the given length and copies elements from the original array.
 *
 * Q4. Is copyOf a deep copy for a 2D array?
 * Ans. Not fully, because the inner row arrays are still shared references.
 */
