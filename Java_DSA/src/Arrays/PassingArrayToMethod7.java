package Arrays;

// Mentor analysis: Array ko method me pass karke dikhaya gaya hai ki method ke andar ka change bahar bhi dikhta hai.

import java.util.Scanner;


public class PassingArrayToMethod7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] x= {1,2,3,4};
        System.out.println(x[2]); //print hoga 3
        // Array ka reference method ko gaya hai.
        change(x);
        System.out.println(x[2]); //print hoga 6 array mai change ho jata hai pass by refrance concept
    }
   public static void change(int[] y){

        // Same array object ke element ko badla gaya hai.
        y[2]=6;
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Java pass-by-value hai, lekin array ke case me reference ki value copy hoti hai.
 * 2. Isliye method ke andar y[2] badalne se bahar x[2] bhi badal jata hai, kyunki dono same array ko point karte hain.
 * 3. Agar method ke andar y ko naye array se reassign kar dein to bahar wala x nahi badlega.
 * 4. Time Complexity: O(1). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Is Java pass by value or pass by reference?
 * Ans. Java is always pass by value; for objects, the value passed is a copy of the reference.
 *
 * Q2. Why does changing y[2] affect x[2]?
 * Ans. Because x and y point to the same array object in memory.
 *
 * Q3. What if y is reassigned inside the method?
 * Ans. The caller reference x will not change, because only the local copy of the reference was changed.
 *
 * Q4. Where are arrays stored in Java?
 * Ans. Array objects are stored in heap memory, while the reference variable is stored according to its scope.
 */
