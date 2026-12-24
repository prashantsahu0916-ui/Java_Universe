package Opps_02.first01;

// Mentor analysis (Hinglish): Student01 ke do objects bane, dono ki apni alag values hain.
// new keyword + setter + show - basic object usage pattern.

public class UseStudent01 {
    public static void main(String[] args) {
        // Mentor: new se heap me object bana, s uska reference hai
        Student01 s=new Student01();
        s.setStudet(10 , 'A' , 10.4);
        s.showStudent();
         // Mentor: dusra object - iski fields pehle wale se bilkul alag hain
         Student01 s1=new Student01();
         s1.setStudet(20, 'B' , 18.8);
         s1.showStudent();


    }
}

/*
IMPORTANT CONCEPTS:
- Har object ki apni field copies hoti hain - s aur s1 ek dusre ko affect nahi karte. Reference variable stack me, object heap me rehta hai.
- Values hardcoded hain; per 10.4/18.8 percentage ke hisaab se kam hain par program ke liye valid double hain - validation na hone ka example.
- Object banate hi default constructor chalta hai, phir setter values bharta hai. Setter bhool jao to default values print hongi.
- Ek hi class se kitne bhi objects ban sakte hain; har new ek fresh instance deta hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What does the new keyword do?
A1. It allocates memory for a new object on the heap and invokes its constructor.
Q2. Do s and s1 share field values?
A2. No, each object has its own copies of instance fields.
Q3. Where are objects and references stored?
A3. Objects live on the heap; reference variables are typically on the stack.
Q4. What prints if setStudet is never called?
A4. Default values: roll 0, a blank/null grade character, and per 0.0.
Q5. How many objects can be created from one class?
A5. Unlimited, subject to available memory; each new creates a separate instance.
*/
