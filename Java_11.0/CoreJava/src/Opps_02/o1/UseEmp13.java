package Opps_02.o1;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye interns ko null karke System.gc() bulata hai taaki finalize chale aur nextId 6 se 4 ho jaye - lekin guarantee nahi hai.
 */

public class UseEmp13 {

    public static void main(String[] args) {

        Emp13 e = new Emp13("Amit ", 40000);
        Emp13 e2 = new Emp13("tillu ", 40000.90);
        Emp13 e3 = new Emp13("pillu ", 40003);

        e.show();
        e2.show();
        e3.show();

        e.showNextId();   // next id 4
        {
            Emp13 intern1 = new Emp13(" rahul ", 4000);
            Emp13 intern2 = new Emp13("kunika ", 4000);
            intern1.show();
            intern2.show();
            intern1.showNextId();  // next id 6
            intern1 = intern2 = null; // dono references hataye, objects GC ke liye eligible
            System.gc(); // wake up call to garbage collector // sirf request hai, order nahi
            System.runFinalization(); // tell to gc that it has to call finalize

        }
        // braces ke baad intern1 ,2 Acess nahi kar sakte uss braces{} ke local
        //variable hai to bo after brace destroy ho jate hai
        //jab bhi GC object ko destroy karta hai to GC class ke ek method (finalize) ko call karta hai
        // uss time ham object destroy hote time koi bhi activity kara sakte hai
        e.showNextId(); // remain next id 6 hogi but intern ka to kaam ho gaya to 4 honi
        // chahiye
        // islye ham yaha finalize method kaa use  karenge ye bhi same constructor ke
//        tarah hota hai par ye object destory hone me automatic call hota GC call krata hai( baki languge
//    destructor kahte hai) to yaha jab bhi intern 1, 2 destroy honge ye automatic
        // call hoga or ham iss time id ho minus kar denge ye constructor ke jese
        // hi utne time call hota hai jitne object destroy hote hai
        // but finalize ek bahut lazy method hai isliye ham isko invoke karne ke liye
        // pahle hame khud se intern 1,2 ko scope se hatana hoga null ka use karke than
        // System.gc() method ko call krate hai ye GC ko wake up call deta hai
        // than ham System.runFinalization() ko call karte ye gc ko batata hai ki tumko
        // finalize ko call karna hai
    }

}
//

/*
IMPORTANT CONCEPTS:
- System.gc() sirf JVM ko hint/request hai; JVM ignore bhi kar sakta hai. runFinalization() bhi guarantee nahi deta.
- Isliye last showNextId() 4 bhi print kar sakta hai aur 6 bhi - output non-deterministic hai. Interview me ye point zaroor bolna.
- Object eligible tab hota hai jab koi live reference na bache; null karna ek tareeka hai, scope khatm hona dusra.
- Block { } ke andar ke variables block ke baad access nahi hote (scope), lekin object tabhi GC hoga jab reference na bache.
- ID reuse wala design galat hai: real system me ID kabhi peeche nahi jati.
- Complexity O(1) logic, GC cost JVM par depend karta hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Does System.gc() guarantee garbage collection?
A1. No, it is only a request or hint to the JVM, which may ignore it.
Q2. When does an object become eligible for GC?
A2. When no live reference can reach it, for example after references are set to null or go out of scope.
Q3. Why is the final nextId output unpredictable?
A3. Because finalize may or may not run before that line executes, so it can print 4 or 6.
Q4. What does System.runFinalization() do?
A4. It requests that pending finalize methods be run, but still gives no guarantee.
Q5. Why is reusing IDs a bad design?
A5. Reused IDs can clash with existing records and break uniqueness in real systems.
*/
