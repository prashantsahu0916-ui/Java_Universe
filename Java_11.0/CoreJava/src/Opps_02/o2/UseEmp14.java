package Opps_02.o2;

// Mentor Analysis: Emp14 ke static counter ko test karne ki koshish, lekin objects Emp13 ke bane hain - yehi is file ka sabse bada bug hai.

import Opps_02.o1.Emp13;

public class UseEmp14 {
    public static void main(String[] args) {
        Emp14.showNextId(); // class ke naam se acces kar sakte hai kyuki aab static method static
        // data ko call kar raha hai
        // if static nahi karte to private(encapculation) data ke karan class name se call nahi kar pate
        // static method sirf static data contain karta hai if
        // instane variable ko call karenge to error aayegi
        // IVQ - kyuki if bo instane variable each instance ke liye alag value contain karta hai
        // so access karenge to confustion hoga java ko
        // ham kisi bhi static variale ya method ko object se call kar sakte hai lekin ye sahi nahi mana jata java usko class se hi
        // replace kar deti hai or call karti hai islye hamesa class name se call karna chahiye
        {

            // Dhyaan do: object Emp13 ka hai, Emp14 ka nahi!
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
                // GC ki sirf request hai, guarantee nahi ki finalize chalega
                System.gc();
                System.runFinalization();

            }
            e.showNextId();
            e = e2 = e3 = null;
            System.gc();
            System.runFinalization();
        }
        // idd block ke baad sare object destroy ho jayenge to aab id minus ho 1 ho jayegi cause of destructor
        // Emp14 ka counter - Emp13 objects se ye badla hi nahi hoga
        Emp14.showNextId();


    }
}

/*
IMPORTANT CONCEPTS
- BUG: Saare objects Emp13 (Opps_02.o1) ke hain, lekin final check Emp14.showNextId() par hai. Emp13 ka apna static counter hai, Emp14 ka nextId kabhi badha hi nahi, isliye aakhri print hamesha 1 aayega - chahe GC chale ya na chale.
- Comments me likha 'next id 4 / 6' Emp13 ke counter ke hisaab se hai (e.showNextId() Emp13 ka static method hai, object se call ho raha hai - legal hai par class name se call karna behtar hai).
- finalize/GC unreliable hai: System.gc() aur System.runFinalization() sirf hint hain; null karne se object turant destroy nahi hota, aur block khatm hona bhi destruction ki guarantee nahi deta.
- Isliye 'block ke baad id minus ho jayegi' wala comment bharosemand nahi hai. Sahi demo ke liye Emp14 ke hi objects banao aur id reuse ka design hi chhodo.
- Logic fix nahi kiya gaya hai, sirf bug note kiya gaya hai taaki original class demo samajh aaye.

INTERVIEW QUESTIONS AND ANSWERS
Q1. What is the main bug in this program?
A1. It creates Emp13 objects but checks Emp14's static counter, which never changed, so the last next-id print stays 1.
Q2. Does System.gc() guarantee garbage collection?
A2. No, it is only a hint to the JVM; collection and finalization may not happen immediately or at all.
Q3. Does setting a reference to null destroy the object?
A3. No, it only makes the object eligible for GC if no other references remain.
Q4. Why call static methods via class name instead of object?
A4. It shows the method belongs to the class and avoids confusion about which object's state is used.
Q5. How would you fix this demo?
A5. Create Emp14 objects consistently and do not rely on finalize() to decrement the counter.
*/
