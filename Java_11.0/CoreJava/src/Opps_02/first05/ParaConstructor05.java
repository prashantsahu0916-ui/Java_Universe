package Opps_02.first05;

public class ParaConstructor05 {

        private int acccId;
        private String accName;
        protected double balance;
        public ParaConstructor05(int id, String str, double d) {
            acccId = id;
            accName = str;
            balance = d;
            System.out.println("Value is initialize");
        }
        public void showaccount(){
            System.out.println("Account Number: " + acccId );
            System.out.println("Account Name: " + accName);
            System.out.println("Balance: " + balance);
        }
    }


