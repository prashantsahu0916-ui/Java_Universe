package Opps_02.o11;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye inheritance + method overriding dikhata hai: Cylinder, Circle ko extend karke getArea() override karta hai aur super se parent version bulata hai.
 */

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
        super(radius); // parent Circle ka constructor, radius set hua
        this.height = height;
    }
    public double getArea() {
        return 2*super.getArea()+2*Math.PI*getRadius()*height;
        // super is complusory in getArea because we are overriding the parent class method and in
        // getRadius it's optional bcz there in no same name method in child class
    }
    public double getVolume(){ // volume = base area x height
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

/*
IMPORTANT CONCEPTS:
- Cylinder height=20, radius=10: surface area = 2*pi*r^2 + 2*pi*r*h, volume = pi*r^2*h.
- getArea override hai: same signature, child version chalega jab object Cylinder ka ho (runtime polymorphism).
- super.getArea() parent wala area deta hai; bina super ke getArea() khud ko hi call karke infinite recursion kar dega.
- getRadius() override nahi hai, isliye super optional hai; private radius child direct access nahi kar sakta, getter zaroori hai.
- Math.pow(radius,2) ki jagah radius*radius simple aur tez hai.
- Negative radius/height validation nahi hai.
- Complexity O(1) har method.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is method overriding?
A1. When a child class provides its own implementation of a parent method with the same signature, the child's version runs for child objects.
Q2. Why is super.getArea() needed inside Cylinder?
A2. Because getArea is overridden; super calls the parent's circle-area version instead of recursing into itself.
Q3. Why can Cylinder not access radius directly?
A3. Because radius is private in Circle; the child must use the public getter getRadius().
Q4. What is runtime polymorphism here?
A4. The JVM decides at runtime which getArea to run based on the actual object type, Cylinder.
Q5. How is cylinder volume calculated here?
A5. As base circle area multiplied by height, using super.getArea() times height.
*/
