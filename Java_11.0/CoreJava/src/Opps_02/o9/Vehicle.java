package Opps_02.o9;

public class Vehicle {
    public Vehicle() {
        System.out.println("Vehicle parent constructor called");
    }
}

class Car  extends Vehicle {
    public Car() {
        System.out.println("Car child constructor called");
    }
}
class UseCar{
    public static void main(String[] args) {
        Car car = new Car();
    }
}