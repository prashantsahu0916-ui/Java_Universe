package Opps_02.o1;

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
            intern1 = intern2 = null;
            System.gc(); // wake up call to garbage collector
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
