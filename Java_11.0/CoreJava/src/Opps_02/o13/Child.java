package Opps_02.o13;

// Child, Parent ko extend karta hai - Parent ki saari cheezein milegi
public class Child extends Parent {
    // static method dobara likha - ye override nahi, method hiding hai
    public static void show() {
        System.out.println("In Show of Child");
    }

    // display() ko override kiya - Child wala chalega, Parent wala nahi
    public void display() {
        System.out.println("In Display of Child");
    }
}
