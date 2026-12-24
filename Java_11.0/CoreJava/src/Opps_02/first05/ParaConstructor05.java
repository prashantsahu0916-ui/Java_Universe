package Opps_02.first05;

// Mentor analysis (Hinglish): Parameterized constructor - har object ko uski apni id, name, balance milta hai.
// first03/first04 ki 'sabko same value' wali kami yahin khatm hoti hai.

public class ParaConstructor05 {

        private int acccId;
        private String accName;
        protected double balance;
        // Mentor: parameters se values aayi - har object alag data lekar banega
        public ParaConstructor05(int id, String str, double d) {
            // Mentor: parameter ki value field me copy hui
            acccId = id;
            accName = str;
            balance = d;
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
- Parameterized constructor object ko creation ke time hi complete state deta hai - setter bhoolne ka risk nahi, aadha-bana object nahi banta.
- Ab koi no-arg constructor nahi hai, isliye new ParaConstructor05() compile error dega. Dono chahiye to dono likhne padenge (overloading).
- Parameter naam id/str/d generic hain; this.acccId = acccId style zyada readable hota hai. Validation nahi hai - negative balance bhi chalega.
- Constructor chaining: ek constructor dusre ko this(...) se call kar sakta hai, woh pehli line honi chahiye.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is a parameterized constructor?
A1. A constructor that accepts arguments so each object can be initialized with different values.
Q2. Why does new ParaConstructor05() fail now?
A2. Because once any constructor is written, Java does not provide the default no-argument one.
Q3. Advantage over setter-based initialization?
A3. The object is fully initialized at creation; there is no risk of forgetting a setter call.
Q4. What is constructor overloading?
A4. Having multiple constructors in a class with different parameter lists.
Q5. What is constructor chaining?
A5. Calling one constructor from another using this(...), which must be the first statement.
*/
