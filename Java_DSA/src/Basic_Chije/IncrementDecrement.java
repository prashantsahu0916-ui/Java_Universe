package Basic_Chije;

/*
 * MENTOR ANALYSIS (Hinglish):
 * ++ aur -- operators: pre-increment (++y) pehle badhata hai phir use hota hai,
 * post-increment (y++) pehle use hota hai phir badhta hai.
 * WARNING: neeche do comments me expected output galat likha hai — mentor note
 * me sahi value di hai, code/logic change nahi kiya. Dhyan se trace karo.
 */

public class IncrementDecrement {
    public static void main(String[] args) {
        int x = 9;
        System.out.println(x); // print: 9
        x++; // x = x + 1 or x += 1 // akeli line me pre/post dono ka result same hota hai
        System.out.println(x); // print: 10

        int y = 10;
        System.out.println(y++); // output will come 10 , post increment = first print(use) than increment
        System.out.println(y); // now output is 11 // sahi hai, y ab 11 ho gaya

        System.out.println(++y);  // here output is 11 bcz increment in first
        // MENTOR NOTE: upar wala comment galat hai. y pehle se 11 tha, ++y pehle
        // 12 karega phir print karega — actual output 12 aayega, 11 nahi.

        int a = 10;
        int b = a++; // b = 10 and a becomes 11 // post: pehle purani value assign, phir a++
        System.out.println(a); // opt is 11
        System.out.println(b); // opt is 10

        b = ++a; // here increment first so b is assigned as 11 and a also becomes 11
        // MENTOR NOTE: ye comment bhi galat hai. a pehle se 11 tha, ++a use 12
        // karega, phir b me 12 assign hoga — a = 12, b = 12 (11 nahi).

    }
}

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. Post-increment (y++): pehle current value use hoti hai, uske baad value
 *    1 se badhti hai. Pre-increment (++y): pehle value badhti hai, phir nayi
 *    value use hoti hai. Same rule -- (decrement) par bhi lagta hai.
 * 2. Akeli statement me (sirf x++; likha ho) pre aur post dono ka final result
 *    same hota hai. Farak tab padta hai jab value usi expression me use ho —
 *    print, assignment ya calculation me.
 * 3. Is file ke do comment-bugs (logic sahi hai, expected output galat likha hai):
 *    - ++y wali line 12 print karegi, kyunki y pehle hi 11 ho chuka tha.
 *    - b = ++a ke baad a = 12 aur b = 12 hoga, kyunki a pehle hi 11 tha.
 *    Lesson: variable ki current value hamesha trace karke chalo, guess mat karo.
 * 4. ++ sirf variable par lag sakta hai, constant par nahi — 5++ compile error hai.
 *    x++ ka matlab x = x + 1 hai, lekin type ke hisaab se cast bhi chhupa hota
 *    hai: byte b = 127; b++; karne se b = -128 ho jata hai (overflow wrap).
 * 5. Ek hi expression me ek variable ko baar-baar ++/-- karna (jaise a++ + ++a)
 *    confusing hota hai — interview me poochha jata hai, real code me avoid karo.
 * 6. Complexity: O(1) time, O(1) space.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. What is the difference between pre-increment and post-increment?
 * A1. In pre-increment, ++y, the value is increased first and then used. In
 *     post-increment, y++, the current value is used first and then increased.
 *
 * Q2. If int y = 10, what do System.out.println(y++) and then println(y) print?
 * A2. The first prints 10 because the old value is used before incrementing,
 *     and the second prints 11 because y has now been increased.
 *
 * Q3. If int a = 10 and int b = a++, what are a and b? What if b = ++a instead?
 * A3. With a++, b gets the old value 10 and a becomes 11. With ++a, a becomes
 *     11 first and b also gets 11.
 *
 * Q4. Is there any difference between x++ and ++x as a standalone statement?
 * A4. No. When the value is not used in the same expression, both simply
 *     increase x by one, so the final result is identical.
 *
 * Q5. Can you apply ++ to a constant like 5++?
 * A5. No, that is a compile-time error. The increment operator needs a variable
 *     whose value can be changed and stored back.
 *
 * Q6. What happens if a byte variable with value 127 is incremented?
 * A6. It overflows and wraps around to -128, because byte range is -128 to 127
 *     and the ++ operator includes an implicit cast back to byte.
 */
