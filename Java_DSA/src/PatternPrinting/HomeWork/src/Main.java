// Mentor notes: Ye IntelliJ ka default template program hai, pattern program nahi; ye welcome message aur 1 se 5 tak numbers print karta hai.
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// Ye modern compact main method hai; class aur String[] args yahan nahi likhe gaye.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    // Loop i ki value 1 se 5 tak ek-ek karke print karega.
    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }
}

/*
 * IMPORTANT CONCEPTS
 * - void main() aur IO.println naye Java versions ke simplified entry point / IO features hain; purane Java version par ye compile nahi hoga.
 * - Loop exactly 5 baar chalta hai aur i ki value har baar 1 badhti hai.
 * - String.format("Hello and welcome!") me koi format specifier nahi hai, isliye text waise hi print hota hai.
 * - Ye file practice pattern nahi hai; ise template samajhkar alag rakhna chahiye.
 * - Time Complexity O(1) hai kyunki loop fixed 5 baar chalta hai; Space O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What does this program print?
 * Ans. It prints a welcome message followed by the values of i from 1 to 5.
 *
 * Q2. Why is there no class declaration here?
 * Ans. This uses the newer compact source file style where a simple main method can be written without an explicit class.
 *
 * Q3. Will this compile on older Java versions?
 * Ans. No, the compact main method and IO class require a newer Java version.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(1) because the loop runs a fixed number of times.
 *
 */
