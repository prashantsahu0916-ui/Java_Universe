package String;
// Mentor analysis: Ye program int ko String me convert karta hai Integer.toString(n) se. Comment me dusra tarika bhi hai: empty string me number jodna.

import java.util.Scanner;

public class IntToString06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n  = scan.nextInt();
//        String s = "";
//        s +=n;
        String s = Integer.toString(n);  // int ko string me convert kiya
        System.out.println(s);


    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Integer.toString(n) int ko uski string representation me badal deta hai, jaise 123 banega "123".
 * 2. String.valueOf(n) bhi wahi kaam karta hai aur null-safe mana jata hai objects ke liye.
 * 3. "" + n shortcut hai lekin bade code me Integer.toString() zyada readable hai.
 * 4. Conversion ke baad number par arithmetic nahi hoga; wapas number chahiye to Integer.parseInt() lagega.
 * 5. Galat string ko parseInt karne par NumberFormatException aata hai.
 * 6. Conversion O(d) time leta hai jahan d digits ki sankhya hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you convert an int to a String in Java?
 * Ans. We can use Integer.toString(), String.valueOf(), or concatenate the number with an empty string.
 *
 * Q2. How do you convert a String back to int?
 * Ans. We use Integer.parseInt(), which parses the numeric string into an int.
 *
 * Q3. What exception occurs if the string is not numeric?
 * Ans. NumberFormatException is thrown when parseInt() receives a non-numeric string.
 *
 * Q4. Which conversion method is most readable?
 * Ans. Integer.toString() clearly shows the intent of converting an integer to a string.
 */
