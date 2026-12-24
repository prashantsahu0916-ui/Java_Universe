package Opps_02.o12;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye overloading + overriding ek saath dikhata hai: Child, Parent ke show(int) ko override aur show(String) se overload karta hai.
 */

public class Parent {
    public void show(int x) {

        System.out.println("In show of parent with int :" + x);

    }

    public void show(double x) {
        System.out.println("In show of parent with double :" + x);

    }
}
    class Child extends Parent{
        public void show(int x){
            super.show(x); // pehle parent wala int show chalega
            // if yaha ham parent ke ko call nahi karenge to sirf ye child ka int show bas call hoga kyuki usi ka
            // object banaya gaya hai lekin iske karan dono call ho jayenge or apna apna output denge
            System.out.println("In show of child with int :"+x);
        }
        public void show(String x){ // ye overload hai, override nahi
            System.out.println("In show of child with String:"+x);
        }
    }

class UseChild {
    public static void main(String[] args) {
        Child obj  = new Child();
        obj.show("ram"); // child ke show me jayega kyuki baha string overloding show method  hai
        obj.show(12.5); // child class ka obj hai to first child class ke show me dudhega lekin nahi milega
        // to fir overloaded method parent ke show me jayega double me
        obj.show(12); // dono int call ho jayegenge super nahi lagaate to sirf child bala call hota kyuki uska object
        // hai to pahle usse me search hota method
    }
}

/*
IMPORTANT CONCEPTS:
- obj.show("ram") -> Child show(String). obj.show(12.5) -> Child me double nahi hai, isliye inherited Parent show(double). obj.show(12) -> Child show(int) override, jo super.show(x) se parent ko bhi bulata hai.
- Overload resolution compile time par hota hai aur inherited methods bhi candidate hote hain.
- Override me signature bilkul same hona chahiye; @Override annotation lagana achhi practice hai taaki galti compile time par pakdi jaye.
- Access modifier override me kamzor (weaker) nahi kar sakte; return type covariant ho sakta hai.
- Complexity O(1).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Which show runs for obj.show(12.5) and why?
A1. The parent's show(double) runs because Child has no double version, so the inherited overloaded method is used.
Q2. What is the difference between overloading and overriding here?
A2. show(String) is overloading with a new parameter type, while show(int) in Child overrides the parent's identical method.
Q3. Why does show(12) print two lines?
A3. Because the child override first calls super.show(x), printing the parent line, then prints its own line.
Q4. Why use @Override annotation?
A4. So the compiler verifies it really overrides a parent method and catches signature mistakes early.
Q5. Can an override reduce visibility, like public to private?
A5. No, the overriding method cannot have weaker access than the parent method.
*/
