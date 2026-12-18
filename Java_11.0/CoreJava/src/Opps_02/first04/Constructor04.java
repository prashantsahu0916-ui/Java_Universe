package Opps_02.first04;

public class Constructor04 {
    private int acccId;
    private String accName;
    protected double balance;
    public Constructor04() {
        System.out.println("Constructor 04 Called");
         acccId = 101;
        accName = "Prashant";
        balance = 10000.01;
        System.out.println("Value is initialize");
    }
    public void showaccount(){
        System.out.println("Account Number: " + acccId );
        System.out.println("Account Name: " + accName);
        System.out.println("Balance: " + balance);
    }
}
