package String;
// Mentor analysis: Ye program string ko char array me badalta hai toCharArray() se aur har character alag line me print karta hai. Ye tab kaam aata hai jab characters ko modify ya sort karna ho.

public class StringToCharArray08 {
    public static void main(String[] args) {
        String s = "Ruhan";
        char[] arr = s.toCharArray();  // string ko char array me badla
        for(char ch: arr) System.out.println(ch);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. toCharArray() string ke characters ki nayi copy array ke roop me deta hai; original string change nahi hoti.
 * 2. Array milne ke baad characters ko swap, sort ya count karna aasan ho jata hai.
 * 3. Wapas string chahiye to new String(arr) use karo.
 * 4. Enhanced for loop (for-each) array ke har element ko ek-ek karke deta hai, index ki zaroorat nahi padti.
 * 5. Conversion O(n) time aur O(n) space leta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What does toCharArray() do?
 * Ans. It converts a string into a new character array containing all its characters.
 *
 * Q2. Why convert a string to a char array?
 * Ans. Because strings are immutable, converting to an array lets us modify, swap, or sort characters.
 *
 * Q3. How do you convert a char array back to a String?
 * Ans. By passing the array to the String constructor: new String(arr).
 *
 * Q4. What is the space complexity of toCharArray()?
 * Ans. It is O(n) because a new array of the same length is created.
 */
