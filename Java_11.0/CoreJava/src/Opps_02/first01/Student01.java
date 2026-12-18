package Opps_02.first01;

public class Student01 {
    private double per;
    private int roll;
    private char grade;
    public void setStudet(int r , char g, double p){
        roll = r;
        grade = g;
        per = p;
    }
    public void showStudent(){
        System.out.println("roll = "+roll+", grade = "+grade+",per = "+per);
    }
}
