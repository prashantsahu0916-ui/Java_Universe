package Opps_02.o2;

public class Emp14 {
    private  int  empid;
    private String empname;
    private  double salary;
    private  static int nextId =1; // jo sabke liye common hota hai usko static banate hai
    public Emp14( String empn, double s) {
        empname = empn;
        salary = s;
        empid = nextId++;
    }
    public void show(){
        System.out.println("id= "+empid + " name= "+empname+ " salary= "+salary);
    }
    public static void showNextId() {
        System.out.println("id of next emp will be :" + nextId);
    }
    @Override
    protected void finalize(){
        --nextId;

    }


}
