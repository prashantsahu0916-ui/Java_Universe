package Opps_02.o10;

public class Vehicle {
    public Vehicle(int x) {
        this((double)x);
        System.out.println("Vehicle Para Constructor called :" + x);

    }
    public Vehicle(double y) {
        System.out.println("Vehicle para double Constructor called :" + y);
    }

}

class Car  extends Vehicle {
    public Car() {
        super(100);
        System.out.println("Car Constructor called");
    }
}
class UseCar{
    public static void main(String[] args) {
        Car car = new Car();
    }
}

