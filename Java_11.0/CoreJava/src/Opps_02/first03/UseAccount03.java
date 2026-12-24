package Opps_02.first03;

// Mentor analysis (Hinglish): Account03 ka object banate hi values ready hain, koi setter call nahi karna pada.
// Comment me explicit initialization ka fayda khud likha hai.

public class UseAccount03 {
    public static void main(String[] args) {
        // Mentor: object bante hi fields me 101/Prashant/10000.01 aa gaye
        Account03 obj = new Account03();
        // Mentor: seedha show - beech me koi setup step nahi
        obj.showaccount();

        // explict initialization - it is use for initialization same value for all objects when all object needs
        // same value where we use this adv - fasted way to initilize value in obj
    }
}

/*
IMPORTANT CONCEPTS:
- Explicit initialization ka fayda: object creation ke turant baad usable state. Kami: dusra account bhi same id/name/balance lekar aayega - real bank me galat hoga.
- Comment ke hisaab se yeh 'fastest way' hai jab sab objects ko same value chahiye - sahi hai, par flexibility zero hai.
- Default constructor yahan bhi Java ne diya hai; field initializers usi ke andar chalte hain.
- Agli files (first04, first05) isi kami ko constructor aur parameterized constructor se door karti hain - sequence samajhna important hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Why does showaccount print values without any setter call?
A1. Because fields were explicitly initialized at declaration, so the object is ready immediately.
Q2. What is the limitation of this approach?
A2. Every object gets identical values, which is wrong when objects need unique data like account numbers.
Q3. Who provides the constructor here?
A3. Java provides a default no-argument constructor since none is written.
Q4. How is this improved in later examples?
A4. By using constructors, especially parameterized ones, to give each object its own values.
Q5. What does obj hold?
A5. A reference to the Account03 object created on the heap.
*/
