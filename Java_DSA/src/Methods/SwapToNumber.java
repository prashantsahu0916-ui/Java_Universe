package Methods;

// Mentor notes: Ye program ek teesre (temporary) variable c ki madad se
// do numbers a aur b ki values swap (aapas me badalna) dikhata hai.
// Output pehle 10 20 aayega, swap ke baad 20 10 aayega.
public class SwapToNumber {
    public static void main(String[] args) {
        int a=10;
        int b=20;
        System.out.println(a+" "+b);
        // Pehle a ki value c me safe rakh li, warna a = b karte hi 10 kho jata.
        int c=a;
        // Ab a me b ki value 20 aa gayi.
        a =b;
        // Aur b me c me rakhi purani a ki value 10 aa gayi. Swap complete.
        b=c;
        System.out.println(a+" "+b);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Swap ke liye temporary variable isliye chahiye kyunki a = b likhte hi
 *    a ki purani value hamesha ke liye kho jati hai. Pehle use c me bacha
 *    lene se wo value baad me b ko di ja sakti hai.
 * 2. Order important hai: c = a, phir a = b, phir b = c. Agar order ulta
 *    kar dein to dono variables me ek hi value aa jayegi.
 * 3. a + " " + b me pehle a number hai, lekin " " string judte hi poora
 *    expression string concatenation ban jata hai, isliye 10 20 print hota
 *    hai, 30 nahi. Dhyaan do: a + b + " " hota to pehle 30 banta.
 * 4. Bina temp variable ke bhi swap ho sakta hai (a = a + b; b = a - b;
 *    a = a - b;) ya XOR se, lekin addition wale tareeke me bade numbers par
 *    overflow ka risk hai aur code padhna mushkil hota hai. Temp variable
 *    wala tareeka sabse safe aur clear hai, interview me yahi prefer karo.
 * 5. Ye swap main ke andar hi kiya gaya hai. Agar swap ko alag method
 *    swap(a, b) me daal dein to Java ke pass-by-value ki wajah se bahar ke
 *    a, b nahi badlenge.
 * 6. Time Complexity: O(1). Space Complexity: O(1), sirf ek extra variable c.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you swap two numbers using a temporary variable?
 * Ans. Store the first value in a temporary variable, copy the second value
 *      into the first variable, and then copy the temporary value into the
 *      second variable.
 *
 * Q2. Why is a temporary variable needed for swapping?
 * Ans. Because assigning b to a directly would overwrite and lose the
 *      original value of a before it can be stored in b.
 *
 * Q3. How can two numbers be swapped without a temporary variable?
 * Ans. Using arithmetic: a = a + b, b = a - b, a = a - b; or using the XOR
 *      operator in a similar three-step pattern.
 *
 * Q4. What is the risk of the arithmetic swap method?
 * Ans. Adding two large numbers can overflow the int range and produce a
 *      wrong result, which the temporary variable method avoids.
 *
 * Q5. Why does a + " " + b print 10 20 and not 30?
 * Ans. Because once a string is involved, the + operator performs string
 *      concatenation instead of numeric addition.
 *
 * Q6. What is the time and space complexity of swapping with a temp variable?
 * Ans. Both are O(1), since it takes a fixed number of steps and one extra
 *      variable.
 */
