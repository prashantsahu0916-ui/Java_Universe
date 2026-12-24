package Basic_Chije;

/*
 * MENTOR ANALYSIS (Hinglish):
 * char data type aur typecasting samajhna hai — char andar se ek number (Unicode
 * code) store karta hai, isliye char ko int me badlo to uska code mil jata hai.
 * 'a' = 97, 'A' = 65 — ye ASCII values DSA me bahut kaam aati hain
 * (jaise ch - 'a' se letter ka index nikalna).
 */

public class CharDataType {
    public static void main(String[] args) {
        char prashant = 'a'; // char single quotes me, String double quotes me likhte hain
        System.out.println(prashant); // print hoga: a

//        typecasting - ek data type se doosra date type conversion
        char ch = 'A';
        int x = ch; // implicit typecasting // chhota type (char) bade (int) me auto convert — widening
        System.out.println(x); // print hoga: 65 ('A' ka code)

        char p = 'a';
        int  y = (int)p; // explicit typecasting // (int) likh ke convert kiya, result same 97
        System.out.println(y); // print hoga: 97

        char t = 'a';
        System.out.println(t+0); // bcz int + int = int also we do  t*1 // arithmetic me char auto int ban jata hai, isliye 97 print hoga

        //integer to character
        int s = 39;
        char h = (char)s; // int -> char narrowing hai, isliye (char) cast zaroori hai
        System.out.println(h); // 39 ka character hai ' (apostrophe), wahi print hoga



    }
}


//ascii values
//a = 97
//A = 65
//1 = 49 0=48

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. char 2 bytes (16-bit) ka hota hai aur ek Unicode character store karta hai.
 *    Java me char unsigned hota hai — range 0 se 65535. Andar se har character
 *    ek number (code) hai; print karte time wo character ke roop me dikhta hai.
 * 2. ASCII values yaad rakho: 'A' = 65, 'a' = 97, '0' = 48. DSA me ch - 'a'
 *    (0-25 index), ch - '0' (digit ki value) jaise tricks isi par chalte hain.
 *    Dhyan do: digit character '1' ka code 49 hai, number 1 nahi.
 * 3. Implicit typecasting (widening): chhote type se bade type me conversion
 *    automatic hota hai, data loss nahi hota — jaise char -> int, int -> double.
 * 4. Explicit typecasting (narrowing): bade se chhote type me cast likhna padta
 *    hai — jaise (char) 39, (int) 3.9. Isme data loss ho sakta hai, isliye Java
 *    tumse explicitly confirm karwata hai.
 * 5. t + 0 me char arithmetic me hissa lete hi int me promote ho jata hai
 *    (binary numeric promotion), isliye result number 97 print hota hai.
 *    Sirf t print karte to 'a' print hota.
 * 6. Edge case: (char) cast me int value 65535 se badi ho to value wrap around
 *    ho jati hai (sirf neeche ke 16 bits rehte hain) aur ajeeb character print
 *    ho sakta hai. Negative int cast karne par bhi aisa hi hota hai.
 * 7. Complexity: O(1) time, O(1) space.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. What is the size and range of char in Java?
 * A1. Char is 2 bytes, 16 bits, and it is unsigned, so its range is 0 to 65535.
 *     It stores a Unicode character, which is why it is bigger than in C.
 *
 * Q2. What is the difference between implicit and explicit typecasting?
 * A2. Implicit casting is automatic when converting from a smaller type to a
 *     larger type, like char to int. Explicit casting needs a cast operator
 *     when converting from a larger type to a smaller type, like int to char,
 *     because data may be lost.
 *
 * Q3. Why does 'a' + 0 print 97 instead of a?
 * A3. In an arithmetic expression, a char is promoted to int using its Unicode
 *     code. The code of 'a' is 97, so the result of the addition is the number 97.
 *
 * Q4. How do you convert a digit character like '7' into the number 7?
 * A4. Subtract '0' from it: '7' - '0' gives 55 - 48, which is 7. This works
 *     because digit characters have consecutive codes starting from 48.
 *
 * Q5. What is the difference between 'a' and "a" in Java?
 * A5. Single quotes denote a char literal, a single character. Double quotes
 *     denote a String, which is an object that can hold many characters.
 */
