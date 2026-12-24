package Methods;

// Mentor notes: Ye program dikhata hai ki Java me primitive value method ko
// pass karne par uski copy jati hai, original variable nahi. Isliye change()
// ke andar x = 10 karne ke baad bhi main wala x 6 hi rehta hai.
public class PassByValueAndReference_08 {
    // Yahan wala x alag copy hai; isko badalne se main wala x nahi badlega.
    public static void change(int x){

        x=10;
    }
    public static void main(String[] args) {
        int x =6;
        System.out.println(x);
        // x ki value 6 copy hokar gayi, x variable khud nahi gaya.
        change(x);  // bcz value is pass 6 is pass not variable both are different
        System.out.println(x);

    }
}


//output will  6 6 not 6 10

/*
 * IMPORTANT CONCEPTS
 * 1. Java hamesha pass-by-value hai. Method call par argument ki value copy
 *    hokar parameter me jati hai; dono variables alag-alag hote hain, chahe
 *    unka naam ek hi (x) kyun na ho.
 * 2. Isliye change() ke andar x = 10 karne se sirf copy badalti hai.
 *    main wala x 6 hi rehta hai, aur output 6 phir 6 aata hai.
 * 3. File ke naam me "Reference" hai, lekin Java me pass-by-reference hota
 *    hi nahi. Objects ke case me bhi reference ki value (address ki copy)
 *    pass hoti hai. Isliye method ke andar object ki fields badalne se
 *    bahar asar dikhta hai, lekin parameter ko naya object assign karne se
 *    bahar wala reference nahi badalta.
 * 4. Isi wajah se do primitive variables ko swap karne wala method Java me
 *    kaam nahi karta: swap(a, b) ke andar ki copy badlegi, bahar ke a, b
 *    waise ke waise rahenge. Swap ya to wahi jagah karo, ya array/object
 *    use karo, ya nayi values return karo.
 * 5. Agar change ki hui value bahar chahiye to method se return karna padega,
 *    jaise int change(int x) { return 10; } aur phir x = change(x);
 * 6. Time Complexity: O(1). Space Complexity: O(1), sirf ek extra copy banti
 *    hai call stack par.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Is Java pass-by-value or pass-by-reference?
 * Ans. Java is always pass-by-value. For objects, the value that is copied
 *      and passed is the reference to the object.
 *
 * Q2. Why does x remain 6 after calling change(x) in this program?
 * Ans. Because only a copy of the value 6 is passed to the method, so
 *      changing the parameter inside the method does not affect the
 *      original variable in main.
 *
 * Q3. If a method modifies an object's field, is the change visible outside?
 * Ans. Yes, because the copied reference points to the same object, so
 *      modifying its fields is visible to the caller.
 *
 * Q4. If a method assigns a new object to its parameter, does the caller's
 *     reference change?
 * Ans. No, because the parameter is only a copy of the reference; reassigning
 *      it does not change the caller's reference.
 *
 * Q5. Why does a swap method not work for two int variables in Java?
 * Ans. Because the method receives copies of the values, so swapping the
 *      copies inside the method leaves the original variables unchanged.
 *
 * Q6. How can a method change a caller's primitive variable?
 * Ans. It cannot change it directly; instead the method should return the
 *      new value and the caller should assign it back to the variable.
 */
