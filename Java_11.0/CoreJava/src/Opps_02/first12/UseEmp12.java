package Opps_02.first12;

public class UseEmp12 {

public static void main(String[] args) {

    Emp12 e = new Emp12("Amit ", 40000);
    Emp12 e2 = new Emp12("tillu ", 40000.90);
    Emp12 e3 = new Emp12("pillu ", 40003);

    e.show();
    e2.show();
    e3.show();

    e.showNextId();
}

}