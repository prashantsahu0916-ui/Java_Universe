package Methods;

// Mentor notes: Ye program method ki basic syntax dikhata hai.
// Ek alag method prashant() banaya gaya hai aur main() se use call kiya gaya hai,
// taaki ek kaam ko naam dekar baar-baar reuse kiya ja sake.
public class Syntax_01 {

    // Method declaration: public = access, static = bina object call hoga,
    // void = koi value return nahi karega, prashant = method ka naam.
    public static void prashant(){
        System.out.println("This is a prashant program.");
    }

    // Program yahin se start hota hai; JVM sabse pehle main() ko call karta hai.
    public static void main(String[] args) {
        // Method call: naam ke baad () aur ; lagana zaroori hai.
        prashant();

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Method ek named block of code hota hai jo ek specific kaam karta hai.
 *    Isse code reusable, readable aur maintain karne me easy ho jata hai.
 * 2. Method ki general syntax hai:
 *    accessModifier static/nonStatic returnType methodName(parameters) { body }
 * 3. Yahan return type void hai, matlab prashant() koi value wapas nahi deta,
 *    sirf print karke khatam ho jata hai.
 * 4. main() static hai, isliye uske andar se bina object banaye sirf static
 *    method ko directly call kar sakte hain. Isi liye prashant() bhi static hai.
 * 5. Method sirf define karne se run nahi hota; use call karna padta hai.
 *    Call ke baad control method ke andar jata hai, kaam khatam hone par
 *    wapas caller (yahan main) ke paas aa jata hai.
 * 6. Is method me koi parameter nahi hai, isliye call me bhi koi argument
 *    nahi diya gaya: prashant();
 * 7. Time Complexity: O(1). Space Complexity: O(1), sirf ek call stack frame
 *    extra banta hai jo constant hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is a method in Java?
 * Ans. A method is a named block of code that performs a specific task and
 *      can be reused by calling it whenever needed.
 *
 * Q2. What does void mean in a method declaration?
 * Ans. Void means the method does not return any value to the caller.
 *
 * Q3. Why is the main method static in Java?
 * Ans. The main method is static so that the JVM can call it without creating
 *      an object of the class.
 *
 * Q4. Can a static method call a non-static method directly?
 * Ans. No, a static method cannot call a non-static method directly because
 *      non-static methods belong to an object. We need an object reference
 *      to call them.
 *
 * Q5. What is the difference between defining and calling a method?
 * Ans. Defining a method only describes what it will do, while calling it
 *      actually executes its code.
 */
