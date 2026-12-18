package Opps_02.first06;

public class UseOvld06 {
    public static void main(String[] args) {
        Ovld06 obj = new Ovld06();
        obj.show(10); // int me jayega
        obj.show('A'); // char nahi hai to next higher type int
        obj.show((byte)25); // short just next higher type
        obj.show("Hello"); // string
        obj.show(12.5f);  // float
        
        
    }
}
