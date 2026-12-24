package Methods;

// Mentor notes: Ye program Java ke built-in Math class ke ready-made methods
// dikhata hai. Khud formula likhne ki jagah Math.sqrt, Math.pow jaise methods
// direct use kiye gaye hain.
public class Build_In_02 {
    public static void main(String[] args){
        //Math. Wale
        // sqrt = square root: sqrt(4) = 2.0 (return type double hai).
        System.out.println(Math.sqrt(4));
        // cbrt = cube root: cbrt(8) = 2.0.
        System.out.println(Math.cbrt(8));
        // floor = neeche wali poori value: floor(8.9) = 8.0.
        System.out.println(Math.floor(8.9));
        // ceil = upar wali poori value: ceil(8.9) = 9.0.
        System.out.println(Math.ceil(8.9));
        // min = dono me se chhoti value: min(3,5) = 3.
        System.out.println(Math.min(3,5));
        // max = dono me se badi value: max(3,5) = 5.
        System.out.println(Math.max(3,5));
        // pow = power: pow(2,3) = 2 ki power 3 = 8.0.
        System.out.println(Math.pow(2,3));
    }

}

/*
 * IMPORTANT CONCEPTS
 * 1. Math class java.lang package me hai, isliye import karne ki zaroorat
 *    nahi padti. Iske saare methods static hain, isliye bina object banaye
 *    Math.methodName() likh kar call karte hain.
 * 2. sqrt(), cbrt(), floor(), ceil() aur pow() double return karte hain,
 *    isliye output 2.0, 8.0, 9.0 jaisa decimal me aata hai, sirf 2 ya 8 nahi.
 * 3. floor() value ko neeche ki taraf round karta hai aur ceil() upar ki
 *    taraf. Negative numbers par dhyaan do: floor(-8.1) = -9.0 hota hai,
 *    ceil(-8.1) = -8.0 hota hai.
 * 4. min() aur max() overloaded hain: int arguments par int return hota hai,
 *    double arguments par double. Yahan 3 aur 5 int hain, isliye result int hai.
 * 5. Edge cases: Math.sqrt(-4) error nahi deta, NaN (Not a Number) deta hai.
 *    Math.pow(2,3) hamesha double deta hai, chahe answer poora number hi kyun
 *    na ho; int chahiye to (int) cast karna padega.
 * 6. Built-in methods use karne se code chhota, fast aur galti-free hota hai,
 *    kyunki ye pehle se tested hote hain.
 * 7. Time Complexity: har Math method O(1) hai. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the Math class in Java?
 * Ans. The Math class is a built-in class in the java.lang package that
 *      provides static methods for common mathematical operations like
 *      square root, power, minimum and maximum.
 *
 * Q2. Why do we not create an object of the Math class?
 * Ans. Because all methods of the Math class are static, so we call them
 *      directly using the class name, for example Math.sqrt(4).
 *
 * Q3. What is the difference between Math.floor() and Math.ceil()?
 * Ans. Math.floor() rounds a value down to the nearest whole number, while
 *      Math.ceil() rounds it up to the nearest whole number.
 *
 * Q4. What does Math.sqrt(-4) return?
 * Ans. It returns NaN, which means Not a Number, because the square root of
 *      a negative number is not a real number.
 *
 * Q5. What is the return type of Math.pow()?
 * Ans. Math.pow() always returns a double, even if the result is a whole
 *      number like 8.0.
 *
 * Q6. How does Math.min() decide whether to return int or double?
 * Ans. Math.min() is overloaded, so the return type depends on the argument
 *      types: int arguments give an int result and double arguments give a
 *      double result.
 */
