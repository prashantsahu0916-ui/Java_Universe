package Basic_Chije;

/*
 * MENTOR ANALYSIS (Hinglish):
 * int par paanch basic operations: + - * / aur % (modulus = remainder).
 * x=5, y=2 par outputs honge 7, 3, 10, 2, 1 — division me decimal kat jata hai
 * aur % bacha hua remainder deta hai. Neeche modulus ki properties bhi likhi hain.
 * Note: class ka naam chhote letter se shuru hai — convention PascalCase hai.
 */

public class arithmeticOperationsOnInt {
   public static void main(String[] args) {
       int x = 5;
       int y = 2;
       System.out.println(x+y); // addition: 7
       System.out.println(x-y); // subtraction: 3
       System.out.println(x*y); // multiplication: 10
       System.out.println(x/y); // int division: 2 (2.5 ka decimal part kat gaya)
       System.out.println(x%y); //give reminder when x divided by y. // modulus: 1

       /* properties of modulus
       1 a%b = a (if a<b)
       2 a%(-b) = a%b
       3 (-a)%b = -(a%b)
        */

       double z = 3.14444080398402840; // decimal literal by default double hota hai
       System.out.println(z); // print hoga approx 3.1444408039840284 — double ki precision limit hai

    }
}

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. Modulus (%) remainder deta hai: 5 % 2 = 1. DSA me % bahut use hota hai —
 *    even/odd check (n % 2 == 0), last digit nikalna (n % 10), number ko
 *    chhota karna (n / 10) — ye teeno digit-problems ki neev hain.
 * 2. Modulus properties (upar wali, sahi scope ke saath): positive a ke liye
 *    a < b ho to a % b = a. Result ka sign hamesha dividend (a) ke sign jaisa
 *    hota hai: (-5) % 2 = -1, lekin 5 % (-2) = 1. Isliye negative numbers par
 *    % ka result negative aa sakta hai — even/odd check me dhyan rakho.
 * 3. Int division truncate karta hai: 5 / 2 = 2. Decimal answer chahiye to ek
 *    operand double banao, jaise 5.0 / 2 = 2.5.
 * 4. Division/modulus by zero: x / 0 aur x % 0 dono par ArithmeticException
 *    aata hai. Double me ye Infinity/NaN deta hai, exception nahi.
 * 5. Overflow: int multiplication/addition range se bahar jaye to value wrap
 *    ho jati hai bina error ke. Bade calculations me long use karo.
 * 6. double z ki print value last digits me thodi alag dikh sakti hai kyunki
 *    double decimal numbers ko binary me approx store karta hai (floating-point
 *    precision). Paise jaise exact decimal ke liye BigDecimal use hota hai.
 * 7. Naming convention: class ka naam PascalCase hona chahiye —
 *    ArithmeticOperationsOnInt. Chhote letter se shuru karna compile error nahi
 *    hai, lekin convention ke khilaf hai aur interview me note hota hai.
 * 8. Complexity: O(1) time, O(1) space.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. What does the modulus operator do, and where is it used?
 * A1. It gives the remainder after division, so 5 % 2 is 1. It is commonly used
 *     to check even or odd with n % 2, and to extract the last digit with n % 10.
 *
 * Q2. What is the sign of the result of -5 % 2 and 5 % -2 in Java?
 * A2. The sign follows the dividend, so -5 % 2 is -1 and 5 % -2 is 1. The sign
 *     of the divisor does not affect the sign of the result.
 *
 * Q3. Why does 5 / 2 print 2 instead of 2.5?
 * A3. Because both operands are integers, Java performs integer division and
 *     truncates the fractional part. Using 5.0 / 2 would give 2.5.
 *
 * Q4. What happens on division or modulus by zero with integers?
 * A4. Both throw an ArithmeticException at runtime. With double values, division
 *     by zero gives Infinity instead of throwing an exception.
 *
 * Q5. Why might a double value print with slightly different last digits?
 * A5. Because double stores numbers in binary floating-point format, and most
 *     decimal fractions cannot be represented exactly, so the stored value is
 *     a very close approximation.
 *
 * Q6. How do you extract the last digit of a number and remove it?
 * A6. The last digit is n % 10, and removing it is n / 10 using integer division.
 *     Repeating these two steps processes all digits of the number.
 */
