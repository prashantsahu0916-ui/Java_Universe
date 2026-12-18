package Opps_02.first03;

public class Account03 {
    private int acccId = 101;
    private String accName = "Prashant";
    protected double balance = 10000.01;
    public void showaccount(){
        System.out.println("Account Number: " + acccId );
        System.out.println("Account Name: " + accName);
        System.out.println("Balance: " + balance);
    }
}
