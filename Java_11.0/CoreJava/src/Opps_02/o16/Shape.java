package Opps_02.o16;

// Mentor Analysis: Interface demo: abstract area(), default volume(), static welcoeme(); Rectangle aur Cylinder dono Shape implement karte hain.

public interface Shape {
    // this is by defult abstract method so we have to overrid it in implemented classes
    // abstract method: har implementing class ko area() likhna padega
    void  area();
    //this is defalut method we may override if need otherwise we don't
    // default method: body ready hai, override optional hai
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
        // interface reference, Rectangle object - polymorphism
        s = new Rectangle(1,2);
        System.out.println("For Rectangle");
        s.area();
        s.volume();

        // wahi reference, Cylinder object - area/volume badal gaye
        s = new Cylinder(1,2);
        System.out.println("For Cylinder");
        s.area();
        s.volume();


    }
}

/*
IMPORTANT CONCEPTS
- Interface ke methods by default public abstract hote hain; implementing class me area() public likhna zaroori hai (visibility kam nahi kar sakte).
- default method (Java 8+) ready body deta hai; Rectangle ne override nahi kiya isliye 'no volume' print hoga, Cylinder ne override kiya hai.
- static interface method sirf Shape.welcoeme() se call hota hai, object/reference se nahi, aur override nahi hota.
- Naam ki spelling: welcoeme, red (radius), valume - galat spelling hai par code chalega; rename nahi kiya. Rectangle area int hai, Cylinder area double (Math.PI).
- Edge case: negative l/b/red/height par koi validation nahi; galat/negative area print ho sakta hai. Complexity O(1).

INTERVIEW QUESTIONS AND ANSWERS
Q1. What are default and static methods in an interface?
A1. Default methods have a body and can be overridden; static methods belong to the interface and are called via the interface name.
Q2. Why were default methods introduced?
A2. To add new methods to interfaces without breaking existing implementing classes.
Q3. Can an interface have variables?
A3. Yes, but they are implicitly public static final constants.
Q4. Interface vs abstract class?
A4. A class can implement many interfaces but extend only one class; interfaces define a contract, abstract classes can share state and code.
Q5. Which volume() runs for Rectangle and Cylinder?
A5. Rectangle uses the interface default; Cylinder uses its own override, decided by the object at runtime.
*/
