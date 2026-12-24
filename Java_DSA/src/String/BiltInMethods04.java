package String;
// Mentor analysis: Ye file String ke built-in methods ke notes ke liye placeholder hai, code notes me hai. Important methods: length(), charAt(), substring(), indexOf(), contains(), equals(), toUpperCase(), toLowerCase(), trim(), replace(), split().

public class BiltInMethods04 {
    public static void main(String[] args) {
       //notes me dekho
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. length() String ka method hai (brackets ke saath), jabki array me length property hoti hai bina brackets ke.
 * 2. charAt(i) index par character deta hai; galat index par StringIndexOutOfBoundsException aata hai.
 * 3. equals() content compare karta hai, == reference/address compare karta hai — strings me hamesha equals() use karo.
 * 4. compareTo() lexicographic (dictionary) order compare karta hai: negative, zero ya positive value deta hai.
 * 5. Zyada tar String methods nayi string return karte hain kyunki String immutable hai; original string change nahi hoti.
 * 6. indexOf() aur contains() andar se O(n) search karte hain.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the difference between length and length()?
 * Ans. length is a property of arrays, while length() is a method of the String class.
 *
 * Q2. Why should we use equals() instead of == for strings?
 * Ans. == compares references or addresses, while equals() compares the actual character content.
 *
 * Q3. What does compareTo() return?
 * Ans. It returns a negative value, zero, or a positive value depending on the lexicographic order of the two strings.
 *
 * Q4. Do String methods modify the original string?
 * Ans. No, because strings are immutable, methods like toUpperCase() return a new string.
 */
