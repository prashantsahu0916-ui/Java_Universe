package Opps_02.o3;

// Mentor Analysis: Utility class: bina instance variable ke sirf static add/max methods, isliye object banane ki zaroorat nahi.

public class MyMath14 {
    // static: MyMath14.add(...) se direct call hoga
    public static void add(int a, int b){
        int c = a+b;
        System.out.println(c);
    }
    public static void max(int a, int b){
       // bada number chuno; barabar ho to else wala b print hoga
       if(a>b){
           System.out.println("GRe no is"+ a);
       }
       else{
           System.out.println("GRe no is"+ b);
       }
    }
}

/*
IMPORTANT CONCEPTS
- Jis class me koi instance state nahi, uske methods static rakhna sahi design hai (jaise java.lang.Math). Dono methods O(1).
- max me a==b ho to else chalega aur b print hoga - value same hai isliye output sahi lagega, par 'greater' shabd technically galat hai.
- Edge case: add me int overflow ho sakta hai (Integer.MAX_VALUE + 1 negative ho jayega); bade numbers ke liye long/Math.addExact use karo.
- Methods value return nahi karte, sirf print karte hain - reuse/test ke liye return karna behtar hota. Utility class ko final + private constructor banana bhi achhi practice hai.

INTERVIEW QUESTIONS AND ANSWERS
Q1. When should a method be static?
A1. When it does not depend on instance state, like utility methods in Math.
Q2. Why avoid creating objects of a utility class?
A2. There is no per-object state, so objects waste memory and add no value.
Q3. What happens on integer overflow in add?
A3. The result wraps around silently; use long or Math.addExact to detect it.
Q4. Should utility methods print or return?
A4. Returning is better for reuse and testing; printing is only for demos.
Q5. How do you prevent instantiation of a utility class?
A5. Make the class final and give it a private constructor.
*/
