package String; //10
// Mentor analysis: Ye program String pool aur interning samjhata hai. Literal strings pool me share hoti hain isliye == true deta hai, lekin new String() har baar heap me naya object banata hai isliye == false aata hai; equals() content compare karke true deta hai.

public class InternignNew {
    public static void main(String[] args) {
//        String str1 = "abc";
//        String str2 = "abc";
//        System.out.println(str1 == str2);   // ture

        String str1 = new String("abc");  // new se heap me naya object banega
        String str2 = new String("abc");
        System.out.println(str1 == str2);   // false   // addrace compare
        // if we compare chrater than it will ture
        // so here we  use fun
        System.out.println(str1.equals(str2)); // ture

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. String literal ("abc") String Constant Pool me store hota hai; same literal dobara use ho to wahi object milta hai.
 * 2. new String("abc") hamesha heap me naya object banata hai, chahe pool me wahi string pehle se ho.
 * 3. == reference/address compare karta hai, equals() character-by-character content compare karta hai.
 * 4. intern() method string ko pool me daal kar pool wala reference return karta hai.
 * 5. Interview rule: strings compare karne ke liye hamesha equals() use karo, == nahi.
 * 6. equals() worst case me O(n) hai jahan n string ki length hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the String Constant Pool?
 * Ans. It is a special memory area where string literals are stored and reused to save memory.
 *
 * Q2. Why does new String("abc") == new String("abc") return false?
 * Ans. Because new creates two separate objects in the heap, so their references are different.
 *
 * Q3. What is the difference between == and equals() for strings?
 * Ans. == compares references, while equals() compares the actual content of the strings.
 *
 * Q4. What does the intern() method do?
 * Ans. It returns the pooled reference of the string, adding it to the pool if it is not already present.
 */
