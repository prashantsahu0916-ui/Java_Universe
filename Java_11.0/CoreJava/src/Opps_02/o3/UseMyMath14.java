package Opps_02.o3;

// Mentor Analysis: Static utility methods ko class name se bina object banaye call karne ka demo.

public class UseMyMath14 {
    public static void main(String[] args) {
        // kyuki class me koi bhi instance variable nahi hai to hame static method bana kar
        //class name se call kar rhae hai jise object bhi nahi ban rha hai to jayda memory nahi lag rahi

        // object nahi bana, class name se direct call - memory bachi
        MyMath14.add(10, 20);
        // 20 bada hai, wahi print hoga
        MyMath14.max(10, 20);
    }

}

/*
IMPORTANT CONCEPTS
- Output: 30, phir 'GRe no is20'. Dono calls O(1) hain.
- Static call ke liye object banana zaroori nahi; object se call karna legal hai par galat practice mani jati hai.
- Edge case: ye demo sirf fixed values (10,20) test karta hai; negative/barabar values ka behaviour MyMath14 ke notes me dekho.

INTERVIEW QUESTIONS AND ANSWERS
Q1. How do you call a static method?
A1. Using the class name, for example MyMath14.add(10, 20), without creating an object.
Q2. What is the output here?
A2. 30 followed by the greater number 20.
Q3. Can static methods be called via an object?
A3. Yes, but it is discouraged because it hides that the method belongs to the class.
Q4. Why is no object needed here?
A4. The methods use only their parameters, not any instance variables.
*/
