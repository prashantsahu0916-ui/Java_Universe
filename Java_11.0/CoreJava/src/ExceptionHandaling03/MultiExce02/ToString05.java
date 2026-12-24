package ExceptionHandaling03.MultiExce02;

// Mentor analysis (Hinglish): Yeh file KHALI hai - sirf package aur empty class hai, koi code nahi.
// Naam se lagta hai toString() topic ke liye placeholder banayi gayi thi, par implement nahi hua.

// Mentor: empty class - na main method, na toString override; run karne par kuch nahi hoga
public class ToString05 {

}

/*
IMPORTANT CONCEPTS:
- USELESS/PLACEHOLDER FILE: isme koi logic, field ya method nahi hai. Chalane layak program nahi hai (main method nahi), sirf compile ho jayegi.
- Naam ke hisaab se expected topic: Object class ka toString() override karna, jo exception/object ko readable string me badalta hai. Default toString ClassName@hashcode deta hai.
- Exception handling se connection: System.out.println(e) andar se e.toString() call karta hai, jo exception class name + message deta hai.
- Aage badhne ke liye: ek class me fields + @Override toString() likho, ya custom exception me toString/getMessage override karke dekho.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is toString() in Java?
A1. A method of Object class that returns a string representation of an object; classes override it for meaningful output.
Q2. What does the default toString() return?
A2. The class name followed by @ and the hexadecimal hash code, like Student@1a2b3c.
Q3. How is toString related to exceptions?
A3. Printing an exception object calls its toString, which shows the exception class name and message.
Q4. Can an empty class compile?
A4. Yes, an empty class compiles fine, but without a main method it cannot be run as a program.
Q5. Why override toString instead of a show method?
A5. Because println, string concatenation and debuggers automatically use toString.
*/
