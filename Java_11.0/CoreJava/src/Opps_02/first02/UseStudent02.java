package Opps_02.first02;

import java.util.Scanner;

public class UseStudent02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the roll no:");
        int roll = sc.nextInt();
        System.out.println("Enter the student name:");
       String name = sc.next();
       System.out.println("Enter the student percent:");
        double p = sc.nextDouble();
        Student02 s = new Student02();
        s.setStudet(roll, name, p);
        s.showStudent();
    }

}
