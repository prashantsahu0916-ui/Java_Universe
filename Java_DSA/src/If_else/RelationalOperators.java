package If_else;

// Mentor notes: Ye file sirf notes hai: relational operators ki list comment me likhi hai,
// main method khali hai isliye run karne par koi output nahi aayega.
public class RelationalOperators {
    public static void main(String[] args) {
       // Relational operators do values ko compare karke true/false dete hain.
       //To compare to quantities
//       a > b
//       a < b
//       a = b
//       a >= b
//       a <= b
//       a != b
//       a == b



    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Relational operators comparison ke liye hote hain aur hamesha boolean (true/false)
 *    result dete hain: > , < , >= , <= , == , != .
 * 2. Sabse common galti: = assignment hai (value dalna), == comparison hai (barabar hai ya
 *    nahi). Comment me 'a = b' likha hai, comparison ke liye sahi operator == hai.
 * 3. Java me if ki condition boolean hi honi chahiye. C ki tarah if(a = b) int ke saath
 *    compile nahi hoga, isse galti jaldi pakdi jati hai.
 * 4. == primitive values (int, double, char) compare karta hai. Objects (jaise String) ke
 *    liye == reference compare karta hai, content ke liye .equals() use karte hain.
 * 5. Relational operators ki precedence arithmetic operators se kam hoti hai, isliye a + b
 *    > c me pehle a + b hota hai, phir comparison.
 * 6. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What are relational operators in Java?
 * Ans. Relational operators compare two values and return a boolean result. They are >, <,
 *      >=, <=, == and !=.
 *
 * Q2. What is the difference between = and ==?
 * Ans. Single = is the assignment operator, it stores a value in a variable. Double == is
 *      the equality operator, it checks whether two values are equal.
 *
 * Q3. Why can we not write if(a = b) for ints in Java?
 * Ans. Because the condition of an if must be boolean in Java, and an assignment of an int
 *      gives an int, so the compiler rejects it. This prevents a common bug.
 *
 * Q4. How do you compare two Strings in Java?
 * Ans. We use the equals() method to compare the content. The == operator only compares
 *      whether both references point to the same object.
 *
 * Q5. What type of value does a relational operator return?
 * Ans. It always returns a boolean value, either true or false.
 */
