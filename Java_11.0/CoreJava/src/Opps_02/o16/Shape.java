package Opps_02.o16;

public interface Shape {
    // this is by defult abstract method so we have to overrid it in implemented classes
    void  area();
    //this is defalut method we may override if need otherwise we don't
    default void volume() {
        System.out.println("This shape has no valume ");
    }

// this is static method and it can't be override
    static void welcoeme() {
        System.out.println("WELCOME TO MENSURATION IN MATHS  ");
    }
}
    class Rectangle implements Shape{
           private int l,b;
           public Rectangle(int l,int b){
               this.l=l;
               this.b=b;
           }
           public void area(){
               int ar = l*b;
               System.out.println("Area of rect is : " + ar);
           }
}
class Cylinder implements Shape{
    private int red , height;
    public Cylinder(int red,int height){
        this.red=red;
        this.height=height;
    }
   public void  area(){
        double area = 2*Math.PI*Math.pow(red,2)+2*Math.PI*height*red;
        System.out.println("Area of Cylinder is : " + area);
    }
    public void volume(){
        double vol = Math.PI*Math.pow(red, 2)*height;
        System.out.println("Volume of Cylinder is : " + vol);
    }
}
class UseShape{
    public static void main(String[] args) {
        Shape.welcoeme();
        Shape s ;
        s = new Rectangle(1,2);
        System.out.println("For Rectangle");
        s.area();
        s.volume();

        s = new Cylinder(1,2);
        System.out.println("For Cylinder");
        s.area();
        s.volume();


    }
}
