package Opps_02.o7;

public class Box {
    private int l, b, h;
    public Box() {
//        System.out.println("Box Constructor");
//        this(0,0,0);     // ye error deta lekin jdk 25 ne kuchh chnage kiya hai baad me discus to abhi yahi mano ye error dega
        this(0,0,0);
        System.out.println("Bos Constructor");

    }
    public Box(int side) {
        this(side, side ,side);
    }

    // This is Master constructor
    public Box(int x, int y, int z) {

        l = x;
        b = y;
        h = z;

    }
    public void showBox() {
        System.out.println(l + " " + b + " " + h);
    }
}
class UseBox{
    public static void main(String[] args) {
        Box box1 = new Box();
        Box box2 = new Box(2);
        Box box3 = new Box(1,2,3);
        box1.showBox();
        box2.showBox();
        box3.showBox();
    }
}
