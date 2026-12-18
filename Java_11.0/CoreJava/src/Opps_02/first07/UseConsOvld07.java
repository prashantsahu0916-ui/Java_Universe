package Opps_02.first07;

public class UseConsOvld07 {
    public static void main(String[] args) {
        ConsOvld07 obj1 = new ConsOvld07();
    ConsOvld07 obj2 = new ConsOvld07(10);
    ConsOvld07 obj3 = new ConsOvld07(4,5,7);
    ConsOvld07 obj4 = new ConsOvld07(obj3);
    obj1.show();
    obj2.show();
    obj3.show();
    obj4.show();
    }
}
