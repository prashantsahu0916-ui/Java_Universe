package Opps_02.first03;

// Mentor analysis (Hinglish): Explicit initialization - fields declaration par hi value de di gayi hai.
// Har object ko same starting values milengi.

public class Account03 {
    // Mentor: declaration par hi value - har naye object me 101 se start
    private int acccId = 101;
    private String accName = "Prashant";
    // Mentor: protected = same package + subclass access; private se zyada open
    protected double balance = 10000.01;
    public void showaccount(){
        System.out.println("Account Number: " + acccId );
        System.out.println("Account Name: " + accName);
        System.out.println("Balance: " + balance);
    }
}

/*
IMPORTANT CONCEPTS:
- Explicit initialization tab kaam ki hai jab har object ki shuruaati value same ho; alag-alag value chahiye to constructor/setter lagega (aage ki files me wahi hai).
- Access modifiers: private (sirf class), protected (package + subclass), public (sab jagah). Balance protected hai, baaki private - design choice par sawal uth sakta hai.
- Koi setter nahi hai, isliye bahar se values badli nahi ja sakti - object ek tarah se fixed data dikhata hai. Balance badalna ho to method chahiye hoga.
- Field initializers constructor se pehle, declaration order me chalte hain.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is explicit initialization?
A1. Assigning values to fields at the point of declaration, so every object starts with those values.
Q2. Difference between private and protected?
A2. Private is accessible only within the class; protected also allows same-package and subclass access.
Q3. When is explicit initialization not enough?
A3. When each object needs different values; then a parameterized constructor or setter is needed.
Q4. In what order do field initializers run?
A4. In declaration order, before the constructor body executes.
Q5. Can outside code change accName here?
A5. No, it is private and there is no setter, so it cannot be modified from outside.
*/
