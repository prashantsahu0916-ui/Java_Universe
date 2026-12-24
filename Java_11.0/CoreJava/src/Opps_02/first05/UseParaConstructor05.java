package Opps_02.first05;

// Mentor analysis (Hinglish): Do objects, dono ki alag values - parameterized constructor ka asli fayda yahin dikhta hai.
// Arguments ka order aur type constructor se match karna chahiye.

public class UseParaConstructor05 {
    public static void main(String[] args) {
        // Mentor: int, String, double - order galat to compile error ya galat data
        ParaConstructor05 obj1 = new ParaConstructor05(101, "Manish", 500.0);
        obj1.showaccount();

        // Mentor: dusra object, bilkul alag account data
        ParaConstructor05 obj2 = new ParaConstructor05(102, "prashant", 2000.00);
        obj2.showaccount();
    }
}

/*
IMPORTANT CONCEPTS:
- Argument order type se match hota hai: (int, String, double). 500 ki jagah 500.0 likha hai kyunki parameter double hai; int bhi auto-widen ho jata.
- Dono objects independent hain - obj1 ka balance badalne se obj2 par asar nahi. Yahi real account system ki neev hai.
- Values hardcoded hain; Scanner se lekar bhi yahi constructor call ho sakta hai, jaise UseStudent02 me setter ke saath hua tha.
- Galat type/order par compile-time error milta hai - constructor ki type safety setter jaisi hi hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. How are arguments matched to constructor parameters?
A1. By position and type; the order must match the parameter list.
Q2. Why is 500.0 passed instead of 500?
A2. The parameter is double; an int would auto-widen, but writing 500.0 makes the type explicit.
Q3. Are obj1 and obj2 independent?
A3. Yes, each has its own field values in separate heap objects.
Q4. What happens if argument types are swapped?
A4. Compilation fails because no matching constructor exists for that signature.
Q5. Can user input be passed to a parameterized constructor?
A5. Yes, read values with Scanner first, then pass them to new.
*/
