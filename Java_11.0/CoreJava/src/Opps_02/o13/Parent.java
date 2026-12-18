package Opps_02.o13;

public class Parent {
    // static method - class se judta hai, object se nahi
    public static void show() {
        System.out.println("In Show of Parent");
    }

    // instance method - object ke hisaab se chalega, override hoga
    public void display() {
        System.out.println("In Display of Parent");
    }
}
