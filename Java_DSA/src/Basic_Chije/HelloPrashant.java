package Basic_Chije;

/*
 * MENTOR ANALYSIS (Hinglish):
 * Pehla program — console par text print karna seekhna hai.
 * println line khatm karke nayi line par le jata hai, print wahi line par rehta hai.
 * Dhyan do: yahan main() bina String[] args ke hai — ye Java 25 ka relaxed
 * launch style hai; classic style me public static void main(String[] args) hota hai.
 */

public class HelloPrashant {
    static void main() { // program yahin se start hota hai (entry point)
        System.out.println("Hello Prashant"); // print karke nayi line par chala jayega
        System.out.print("Hello Sahu"); // print karke cursor isi line ke end par rukega

    }
}

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. System.out.println vs System.out.print: println text ke baad newline add
 *    karta hai, print nahi karta. Is program ka output: pehli line
 *    "Hello Prashant", doosri line "Hello Sahu" (bina newline ke end).
 * 2. System.out kya hai: System ek class hai, out uska static field hai jo
 *    console (standard output) ko represent karta hai, aur println usi par
 *    call hone wala method hai.
 * 3. main method: JVM program ko main() se start karta hai. Classic signature
 *    hai public static void main(String[] args). Java 25 se main bina args ke
 *    aur bina public ke bhi chal sakta hai (relaxed launch protocol), lekin
 *    interview me classic signature hi expected hai.
 * 4. static kyun: main static hai taaki JVM bina object banaye use call kar sake.
 * 5. String literal double quotes me hota hai — "Hello Prashant" ek String hai.
 *    Har statement ke end me semicolon zaroori hai.
 * 6. Class ka naam aur file ka naam: public class HelloPrashant hai, isliye file
 *    ka naam bhi HelloPrashant.java hona chahiye, warna compile error aayega.
 * 7. Complexity: O(1) time, O(1) space.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. What is the difference between print and println?
 * A1. print displays the text and keeps the cursor on the same line, whereas
 *     println displays the text and then moves the cursor to the next line.
 *
 * Q2. What is the standard signature of the main method?
 * A2. public static void main(String[] args). The JVM searches for this method
 *     to start the program, and args holds command-line arguments.
 *
 * Q3. Why is main static?
 * A3. So that the JVM can call it directly on the class without creating an
 *     object first. At program startup, no objects exist yet.
 *
 * Q4. What does System.out mean?
 * A4. System is a built-in class, and out is its static field representing the
 *     standard output stream, usually the console. Methods like println are
 *     called on that stream.
 *
 * Q5. Can a public class have a different name than its file?
 * A5. No. If a class is declared public, the file name must exactly match the
 *     class name, otherwise the compiler gives an error.
 */
