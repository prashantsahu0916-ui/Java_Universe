package Opps_02.first01;

// Mentor analysis (Hinglish): Pehli OOP class - private fields + setter/show method, encapsulation ki shuruaat.
// Yeh sirf blueprint hai, chalane ke liye UseStudent01 hai.

public class Student01 {
    // Mentor: private field - bahar se direct access band (encapsulation)
    private double per;
    private int roll;
    private char grade;
    // Mentor: setter se value set hoti hai; naam me spelling 'Studet' hai, waisa hi rakha
    public void setStudet(int r , char g, double p){
        roll = r;
        grade = g;
        per = p;
    }
    // Mentor: display method - fields ki current value print karta hai
    public void showStudent(){
        System.out.println("roll = "+roll+", grade = "+grade+",per = "+per);
    }
}

/*
IMPORTANT CONCEPTS:
- Class = blueprint, object = uski instance. Fields private rakhna encapsulation hai; bahar wali class sirf public methods se baat karti hai.
- Koi constructor nahi likha, isliye Java default constructor deta hai aur fields default values (0, '\u0000', 0.0) se start hote hain.
- Setter me koi validation nahi - negative roll ya 200% per bhi set ho jayega. Real code me setter me check lagta hai. Grade char hai, sirf ek character.
- Method naam setStudet me typo hai par dono files me consistent hai isliye chalta hai; rename karna ho to dono jagah badalna padega.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is encapsulation?
A1. Hiding internal data with private fields and exposing controlled access through public methods.
Q2. Why are the fields private here?
A2. So outside classes cannot change them directly; all changes go through methods where validation can be added.
Q3. What are default values of int, char and double fields?
A3. 0, the null character '\u0000', and 0.0 respectively.
Q4. Is setStudet a constructor?
A4. No, it is a regular setter-like method; a constructor has the same name as the class and no return type.
Q5. What validation could be added in the setter?
A5. Check roll is positive, percentage is between 0 and 100, and grade is a valid letter.
*/
