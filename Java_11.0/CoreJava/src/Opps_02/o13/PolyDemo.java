package Opps_02.o13;

public class PolyDemo {
    public static void main(String[] args) {
        // Reference Parent ki, object bhi Parent ka
        Parent p;
        p = new Parent();
        p.show();      // Parent ka show chalega  - static hai, reference se decide hota hai
        p.display();   // Parent ka display chalega kyuki parent's ref and parent's obj

        // Reference Parent ki, object Child ka - yehi polymorphism hai
        p = new Child();
        p.show();      // Parent ka show hi chalega - static override nahi hota
        p.display();   // Child ka display chalega - object se decide hota hai
    }
}
