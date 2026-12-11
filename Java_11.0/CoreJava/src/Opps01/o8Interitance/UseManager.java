package Opps01.o8Interitance;

import java.sql.SQLOutput;

public class UseManager {
    public static void main(String[] args) {
        Manager boss = new Manager();
        // yaha hamne child class ka object banaye hai
        boss.setEmp("Ashish", 500000.0);
        // method child me nahi milega to parent me jayegi
        boss.setBonus(250000.0);
        // child me mil jayega to parent me nahi jayegi


        System.out.println("Nmae of Manager :" + boss.getName());   // Ashsih , parent me jayegi

        System.out.println("Total income of manager :" + boss.getIncome());  // child me jayegi

    }
}
