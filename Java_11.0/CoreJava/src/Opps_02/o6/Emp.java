package Opps_02.o6;

public class Emp {
    private int id;
    private String name;
    private double salary;
//    public Emp(int id, String name, double salary) { // java recomend karti hai ki constructor ke
//    parameter me same name rakho as instande variable
    // is good programming practice but when we intialize java gets confused which is isntance variale
    // or which is parameter and it will intialize as
    //defulat value below
     // String = String; // value null
     // name = name;   // 0
    // salary = salary //0.0
//    }


    // help of this we can celarify
    public Emp(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public void show() {
        System.out.println("ID: "+id+" name: "+name+" salary: "+salary);
    }
}
 class UseEnp{
    public static void main(String[] args) {
        Emp emp = new Emp(1,"Jack",20000);
        emp.show();
    }
 }
