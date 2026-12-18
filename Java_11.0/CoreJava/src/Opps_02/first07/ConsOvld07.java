package Opps_02.first07;

public class ConsOvld07 {
    private int l, b, h;
    public ConsOvld07() {
        l =b =h= 0;
    }
    public ConsOvld07(int side) {
        l = b= h = side;

    }
    public ConsOvld07(int length, int breadth, int hight) {
        l = length;
        b = breadth;
        h = hight;

    }
    //copy constructor
    public ConsOvld07( ConsOvld07 P) {
        l = P.l;
        b = P.b;
        h = P.h;
    }
    public void show() {
        System.out.println("length = " + l + ", breadth = " + b + ", hight = " + h);

    }
}
