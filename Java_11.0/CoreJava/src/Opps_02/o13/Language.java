package Opps_02.o13;

// Mentor Analysis: Abstract class + runtime polymorphism: ek hi Language reference se Hindi/English/French object ka greet() chal raha hai.

public abstract
class  Language {
    // abstract method: body nahi, child ko implement karna hi padega
    public abstract  void greet();
}
 class Hindi extends Language{
    public void greet(){
    System.out.println("Suprabhat !");
    }
}
 class English extends Language {
    public void greet() {
        System.out.println("GoodMorning !");
    }
}
class Frech extends Language {
    public void greet() {
        System.out.println("Bonjour !");
    }
}
class UseLanguage {
    public static void main(String[] args) {
        Language l;
        // reference parent type ki, object child ka - upcasting
        l = new Hindi();
        l.greet();

        // wahi reference, naya object - greet() ka behaviour badal gaya
        l = new English();
        l.greet();


        l = new Frech();
        l.greet();
    }
}

/*
IMPORTANT CONCEPTS
- Abstract class ka object nahi banta; sirf reference ban sakta hai, object hamesha concrete subclass ka hoga.
- Method overriding + dynamic dispatch: kaunsa greet() chalega ye runtime par object decide karta hai, reference nahi. O(1) dispatch.
- Har subclass ko abstract greet() implement karna compulsory hai, warna subclass bhi abstract declare karni padegi.
- Edge case: l null ho to l.greet() NullPointerException dega. Class name 'Frech' spelling galat hai (French) par logic par asar nahi; rename nahi kiya gaya.
- Ek file me ek hi public class (Language) hai, baaki package-private - ye Java rule hai.

INTERVIEW QUESTIONS AND ANSWERS
Q1. What is an abstract class?
A1. A class declared abstract that cannot be instantiated and may contain abstract methods subclasses must implement.
Q2. Why use a parent reference for child objects?
A2. It enables polymorphism: one reference type can point to many subclass objects, so code stays flexible and extensible.
Q3. Which greet() runs, based on reference or object?
A3. The object decides at runtime; this is dynamic method dispatch.
Q4. Can an abstract class have constructors and concrete methods?
A4. Yes, both are allowed; the constructor runs via the subclass constructor using super().
Q5. Abstract class vs interface?
A5. Abstract class supports state and constructors and single inheritance; interface supports multiple inheritance of type and mainly defines a contract.
*/
