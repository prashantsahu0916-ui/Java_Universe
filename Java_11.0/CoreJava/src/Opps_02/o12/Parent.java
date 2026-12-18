package Opps_02.o12;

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
            super.show(x);
            // if yaha ham parent ke ko call nahi karenge to sirf ye child ka int show bas call hoga kyuki usi ka
            // object banaya gaya hai lekin iske karan dono call ho jayenge or apna apna output denge
            System.out.println("In show of child with int :"+x);
        }
        public void show(String x){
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
