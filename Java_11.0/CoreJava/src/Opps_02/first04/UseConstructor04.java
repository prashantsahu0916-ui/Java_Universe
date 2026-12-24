package Opps_02.first04;

// Mentor analysis (Hinglish): new Constructor04() likhte hi constructor khud chala - print se dikh bhi jayega.
// Comment me wahi rule likha hai: jitne objects, utni baar constructor.

public class UseConstructor04 {
    public static void main(String[] args) {
        // Mentor: is ek line me memory + constructor call dono ho gaye
        Constructor04 obj = new Constructor04();
        // for one object constructor calls one time , number of objects created is equal to number of time
        // constructors call automatically
        // Mentor: values constructor pehle hi bhar chuka hai
        obj.showaccount();
    }
}

/*
IMPORTANT CONCEPTS:
- Output order: pehle 'Constructor 04 Called', 'Value is initialize', phir account details - isse constructor ka automatic call prove hota hai.
- Dusra object banaoge to constructor phir chalega aur wahi values phir set hongi. Constructor ko obj.Constructor04() jaise manually call nahi kar sakte.
- new ke bina sirf reference declare karne se constructor nahi chalta aur reference null rehta hai; us par method call = NullPointerException.
- Object creation ke steps: memory allocate, fields default, field initializers, constructor body, phir reference assign.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. When exactly is the constructor invoked?
A1. Immediately when new creates the object, before the reference is assigned.
Q2. Can you call a constructor manually like a method?
A2. No, constructors are invoked only through new (or this/super chaining).
Q3. What if only a reference is declared without new?
A3. It stays null and calling methods on it throws NullPointerException.
Q4. What will the output order be here?
A4. Constructor messages first, then the account details from showaccount.
Q5. Does creating two objects call the constructor twice?
A5. Yes, once per object creation.
*/
