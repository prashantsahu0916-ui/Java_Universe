/*
 * MENTOR ANALYSIS (Hinglish):
 * Ye IntelliJ ka default template hai — compact source file style (Java 25).
 * Isme class likhne ki zaroorat nahi, seedha void main() se program start hota hai.
 * Pehle welcome print hota hai, phir for loop se i = 1 se 5 tak print hota hai.
 * Interview me classic style (public class + public static void main(String[] args))
 * bhi aana chahiye, kyunki zyada tar codebases wahi use karte hain.
 */
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() { // entry point — JVM yahin se execution start karta hai
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!")); // IO.println = System.out.println ka short form (Java 25)

    for (int i = 1; i <= 5; i++) { // i=1 se start, 5 tak chalega, har baar i++ (total 5 baar)
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i); // "i = " text + i ki value jud ke print hogi (string concatenation)
    }
}

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. Entry point: JVM main() method se program start karta hai. Classic form hai
 *    public static void main(String[] args). Java 25 (JEP 512) me compact source
 *    files aaye — bina class ke, sirf void main() likh ke bhi program chal sakta hai.
 *    Ye file usi naye style me hai; purane Java versions par ye compile nahi hogi.
 * 2. IO.println: Java 25 me java.lang.IO class aayi jo System.out.println ka
 *    short version hai. Dono ka kaam same hai — console par line print karna.
 * 3. String.format("Hello and welcome!") yahan extra hai — format tab use hota hai
 *    jab %d, %s jaise placeholders me values bharni hon. Bina placeholder ke seedha
 *    IO.println("Hello and welcome!") hi kaafi tha.
 * 4. for loop ke 3 hisse: initialization (int i = 1), condition (i <= 5, har
 *    iteration se pehle check hoti hai), update (i++). Condition false hote hi loop rukta hai.
 * 5. "i = " + i me + operator string concatenation hai, addition nahi — kyunki ek
 *    side String hai, doosri side (int i) automatically String me convert ho jata hai.
 * 6. Complexity: loop 5 baar chalta hai, matlab O(n) time jahan n = iterations;
 *    extra space O(1) hai (sirf ek variable i).
 * 7. Edge case: agar condition galti se i >= 1 jaisi likh di aur i badhta raha,
 *    to loop kabhi khatm nahi hoga (infinite loop). Condition hamesha aisi rakho
 *    jo kabhi na kabhi false ho.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. What is the entry point of a Java program?
 * A1. The main method. In classic Java it is public static void main(String[] args),
 *     and the JVM looks for this exact method to start execution. From Java 25,
 *     compact source files also allow a simple void main() without a class.
 *
 * Q2. Why is main declared static in classic Java?
 * A2. Because the JVM calls it without creating an object of the class. Static
 *     methods belong to the class itself, so no instance is needed to invoke main.
 *
 * Q3. What is the difference between print and println?
 * A3. print writes the text and keeps the cursor on the same line, while println
 *     writes the text and then moves the cursor to a new line.
 *
 * Q4. What are the three parts of a for loop?
 * A4. Initialization, which runs once at the start; the condition, which is checked
 *     before every iteration; and the update, which runs after every iteration.
 *
 * Q5. In "i = " + i, why does + not do addition?
 * A5. Because one operand is a String, so the + operator performs string
 *     concatenation and the int value is converted to text before joining.
 *
 * Q6. What is String.format used for?
 * A6. It builds a formatted string using placeholders like %d for integers and %s
 *     for strings. If there are no placeholders, using it is unnecessary.
 */
