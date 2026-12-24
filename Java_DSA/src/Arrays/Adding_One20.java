package Arrays;

// Mentor analysis: Array ko ek bade number ke digits samajhkar usme 1 add kiya gaya hai; carry peeche se aage badhta hai.

import java.util.Collections;
import java.util.Vector;

public class Adding_One20 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,8,9};
        System.out.println(addOne(arr));
    }
     public static Vector<Integer> addOne(int[] arr) {
        Vector<Integer>  ans = new Vector<>();
        int n = arr.length;
        // +1 ka carry last digit se start hoga.
        int carry = 1;
        for (int i = n - 1; i >= 0; i--) {
            if(arr[i]+carry <= 9){
                ans.add(arr[i]+carry);
                carry = 0;
            }
            else{   //JAB  10 ho jaye value me
                ans.add(0);
                carry = 1;
            }
        }
        if(carry == 1) ans.add(1);   //staring me 10 hone ke karan 0 ho jaye or carry 1 bach jaye ex 999 so 1000
        // Digits ulta order me bane the, isliye reverse kar diya.
        Collections.reverse(ans);
        return ans;

        /// home work in array video 6 hour se pahle isi ke niche bo karna hai tujhe ajj 6 dec hai
    }

}

/*
 * IMPORTANT CONCEPTS
 * 1. Har element ek digit (0-9) mana gaya hai; 9 par carry aage jata hai, jaise 999 + 1 = 1000.
 * 2. Vector purani synchronized list hai; aaj ke code me aam taur par ArrayList zyada use hota hai.
 * 3. Edge case: khaali array par answer [1] aayega. Digit 9 se bada ho to logic sahi nahi rahega.
 * 4. Time Complexity: O(n). Space Complexity: O(n), kyunki answer ke liye nayi list bani hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you add one to a number represented as an array?
 * Ans. I traverse the array from right to left with an initial carry of one, add the carry to each digit, and continue while the carry remains.
 *
 * Q2. Why do you reverse the result?
 * Ans. Because digits are generated from least significant to most significant, so reversing gives the correct order.
 *
 * Q3. What happens for 999?
 * Ans. All digits become zero and a final carry of one is added, giving 1000.
 *
 * Q4. What is the time complexity?
 * Ans. The time complexity is O(n) because each digit is processed once.
 */
