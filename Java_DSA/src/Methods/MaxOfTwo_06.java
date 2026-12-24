package Methods;

// Mentor notes: Class ka naam MaxOfTwo hai lekin ye program asal me 3 numbers
// (a, b, c) me se sabse bada number return karne wala method dikhata hai.
// Iska main point hai ki int return type wale method me har condition me
// return hona compulsory hai, isliye last me else return c; likha gaya hai.
public class MaxOfTwo_06 {
    // Teen parameters a, b, c; jo sabse bada hoga wahi return hoga.
    public static int max(int a , int b, int c){
        // a dono se bada ya barabar hai to a hi max hai.
        if(a>=b && a>=c) return a;
        // Warna b dono se bada ya barabar hai to b max hai.
        else if(b>=a && b>=c) return b;         //else statement likhana is mendetory becouse without else in some
        // Dono condition fail matlab c sabse bada hai.
        else return c;                          //condition return are not hit but return hit is compulsory in
    }                                           // return type
                                                // without else we give extra retun type 1.56
    public static void main (String[] args) {

        // max(1,2,3) me 3 sabse bada hai, isliye output 3 aayega.
        System.out.println(max(1,2 ,3));
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Naam MaxOfTwo hai lekin method 3 numbers leta hai; naam par mat jao,
 *    parameters dekho. Achha naam maxOfThree hota, lekin logic sahi hai.
 * 2. >= use kiya gaya hai, sirf > nahi. Isse barabar values par bhi koi ek
 *    value pakka return hoti hai, jaise max(5,5,5) = 5.
 * 3. && ka matlab hai dono conditions true honi chahiye. a tabhi max hai jab
 *    wo b se bhi bada/barabar ho aur c se bhi.
 * 4. Return type int hai, isliye compiler ko guarantee chahiye ki har path
 *    par return hoga. Agar last else hata dein aur sirf if / else if rakhein,
 *    to compiler error dega: missing return statement, kyunki uske hisaab se
 *    ek aisi condition bachi hai jisme koi return nahi hoga. Iska dusra
 *    solution hai method ke end me ek extra return statement likhna.
 * 5. Yehi kaam Math.max(Math.max(a,b),c) se ek line me ho jata hai, lekin
 *    if-else wala tareeka condition aur return ki practice ke liye achha hai.
 * 6. Edge cases: negative numbers par bhi logic sahi chalta hai, jaise
 *    max(-1,-2,-3) = -1. Koi overflow ka risk nahi hai kyunki sirf
 *    comparison ho raha hai, calculation nahi.
 * 7. Time Complexity: O(1), zyada se zyada 4 comparisons.
 *    Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Why is the final else return statement necessary in this method?
 * Ans. Because the method has an int return type, the compiler must be sure
 *      that a value is returned on every possible path; without the final
 *      else, it reports a missing return statement error.
 *
 * Q2. What is the alternative to writing the final else?
 * Ans. We can write an extra return statement at the end of the method,
 *      outside the if-else chain, so that every path returns a value.
 *
 * Q3. Why is >= used instead of > in the comparisons?
 * Ans. Using >= ensures that even when values are equal, one of them is
 *      selected and returned as the maximum.
 *
 * Q4. What does the && operator do?
 * Ans. The && operator is logical AND; the overall condition is true only
 *      when both sides are true, and it short-circuits if the first side
 *      is false.
 *
 * Q5. How can the maximum of three numbers be found in one line?
 * Ans. By nesting Math.max, like Math.max(Math.max(a, b), c).
 *
 * Q6. What is the time complexity of this method?
 * Ans. The time complexity is O(1) because it performs only a fixed number
 *      of comparisons.
 */
