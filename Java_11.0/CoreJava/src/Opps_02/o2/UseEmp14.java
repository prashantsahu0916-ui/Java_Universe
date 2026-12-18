package Opps_02.o2;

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
                System.gc();
                System.runFinalization();

            }
            e.showNextId();
            e = e2 = e3 = null;
            System.gc();
            System.runFinalization();
        }
        // idd block ke baad sare object destroy ho jayenge to aab id minus ho 1 ho jayegi cause of destructor
        Emp14.showNextId();


    }
}
