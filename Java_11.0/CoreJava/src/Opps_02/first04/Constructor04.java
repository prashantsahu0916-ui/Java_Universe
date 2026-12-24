package Opps_02.first04;

// Mentor analysis (Hinglish): No-arg constructor - object bante hi automatically call hota hai aur values set karta hai.
// Constructor ka naam class jaisa, return type bilkul nahi.

public class Constructor04 {
    private int acccId;
    private String accName;
    protected double balance;
    // Mentor: constructor - naam class wala, return type nahi (void bhi nahi)
    public Constructor04() {
        // Mentor: yeh print proof hai ki constructor khud chala, bulana nahi pada
        System.out.println("Constructor 04 Called");
         acccId = 101;
        accName = "Prashant";
        balance = 10000.01;
        System.out.println("Value is initialize");
    }
    public void showaccount(){
        System.out.println("Account Number: " + acccId );
        System.out.println("Account Name: " + accName);
        System.out.println("Balance: " + balance);
    }
}

/*
IMPORTANT CONCEPTS:
- Constructor object creation par automatically chalta hai, ek object ke liye sirf ek baar. Kaam: fields ko valid starting state dena.
- Jaise hi khud ka constructor likha, Java default constructor dena band kar deta hai - yahan no-arg khud likha hai isliye new Constructor04() chalta hai.
- Explicit initialization se fark: constructor me logic (print, calculation, validation) bhi chal sakta hai, sirf value assign nahi.
- Har object ko ab bhi same values milti hain - alag values ke liye parameterized constructor (first05) chahiye. Constructor overload ho sakta hai, override nahi.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is a constructor?
A1. A special block with the class name and no return type, called automatically when an object is created to initialize it.
Q2. How many times is a constructor called for one object?
A2. Exactly once, at object creation.
Q3. What happens to the default constructor when you write your own?
A3. Java stops providing it; only the constructors you write are available.
Q4. Can a constructor have a return type?
A4. No; if you add void it becomes a regular method, not a constructor.
Q5. Can constructors be overloaded?
A5. Yes, with different parameter lists; they cannot be overridden or inherited.
*/
