package Opps_02.o11;

public class Circle {
    private int radius;
    public Circle(int radius) {
        this.radius = radius;
    }
    public double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }
    public int getRadius() {
        return radius;
    }
}
class Cylinder extends Circle {
    private int height;
    public Cylinder(int height , int radius) {
        super(radius);
        this.height = height;
    }
    public double getArea() {
        return 2*super.getArea()+2*Math.PI*getRadius()*height;
        // super is complusory in getArea because we are overriding the parent class method and in
        // getRadius it's optional bcz there in no same name method in child class
    }
    public double getVolume(){
        return super.getArea()*height;
        // here also we have to write the super keyword bcz we have overrriden the getArea method in child class
        // and here we need same name method of parent class that by we are calling parent's class method getArea not child class

    }
    public double cirArea(){
        return super.getArea();
    }
}
class UseCylinder{
    public static void main (String[] args){
        Cylinder cylinder = new Cylinder(20 ,10);
        System.out.println("Area of cylinder is "+cylinder.getArea());
        System.out.println("Volume of cylinder is "+cylinder.getVolume());
        // if hamko chaiye cylinder ke circular part ka area to uske liye hamko parent class ke method
        // ko call karna  padega lekin aab ham child ke obj se parent ko call nahi kar payaenge yaha se kyuki
        // bo override ho gaya  hai iss liye hamne child me ek extra method banaya hai jo ki uss method ko super ki
//        help se call kar ke hamko value return kar raha hai or aab ham usko call karenege
        System.out.println("Area of circular part of cylinder is "+cylinder.cirArea());
    }
}
