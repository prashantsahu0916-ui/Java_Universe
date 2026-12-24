package Methods;

// Mentor notes: Ye program parameters aur arguments ka farak dikhata hai.
// Method banate time jo variables likhte hain wo parameters hain, aur method
// call karte time jo actual values bhejte hain wo arguments hain.
public class Arguments_04 {
     // a aur b parameters hain: ye sirf placeholders hain, value call par milegi.
     public static void sum(int a , int b){      //parameters

         System.out.println(a+b);
     }

    public static void main(String[] args) {

         // 10 aur 20 arguments hain: ye actual values a aur b me copy hongi.
         sum(10,20);   // arguments
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Parameter method ki definition me likha jata hai (int a, int b), jabki
 *    argument method call me diya jata hai (10, 20). Interview me ye farak
 *    aksar poochha jata hai.
 * 2. Call ke time arguments ki values order ke hisaab se parameters me copy
 *    hoti hain: pehla argument 10 pehle parameter a me, dusra 20 b me.
 * 3. Arguments ki count, type aur order parameters se match hona chahiye.
 *    sum(10) ya sum(10,20,30) ya sum("10",20) compile-time error dega.
 * 4. Chhoti type ki value badi type me apne aap ja sakti hai (widening),
 *    jaise int argument double parameter me chal jayega, lekin double
 *    argument int parameter me bina cast ke nahi chalega.
 * 5. Ye method void hai, isliye sum print to karta hai lekin value return
 *    nahi karta. Agar result aage use karna hai to return type int rakhna
 *    padega.
 * 6. Edge case: bahut bade int jodne par overflow ho sakta hai, jaise
 *    Integer.MAX_VALUE + 1 negative ho jata hai. Bade numbers ke liye long
 *    use karna chahiye.
 * 7. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the difference between parameters and arguments?
 * Ans. Parameters are the variables declared in the method definition,
 *      while arguments are the actual values passed when the method is
 *      called.
 *
 * Q2. What happens if the number of arguments does not match the parameters?
 * Ans. The compiler gives an error because the method call must match the
 *      method signature in number, type and order of arguments.
 *
 * Q3. Can we pass an int argument to a double parameter?
 * Ans. Yes, Java automatically widens an int value to double, so it is
 *      allowed without any explicit cast.
 *
 * Q4. Why can this sum method's result not be stored in a variable?
 * Ans. Because its return type is void, which means it does not return any
 *      value; it only prints the sum.
 *
 * Q5. What is integer overflow in Java?
 * Ans. Integer overflow happens when a calculation exceeds the range of int,
 *      and the result wraps around to a negative value instead of giving
 *      an error.
 */
