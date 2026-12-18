package Opps_02.first02;

public class Student02 {

        private double per;
        private int roll;
        private String name;
        public void setStudet(int r , String g, double p){
            roll = r;
            name = g;
            per = p;
        }
        public void showStudent(){
            System.out.println("roll = "+roll+", Name = "+name+",per = "+per);
        }
    }


