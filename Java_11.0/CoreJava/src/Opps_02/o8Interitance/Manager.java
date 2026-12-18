package Opps_02.o8Interitance;

public class Manager extends Emp {
    private double bonus;

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    public double getIncome() {
        double total;
       total = getSal()+bonus;   // ye child class hai or parent class ka data private hai to ye unko access nahi kar sakti
                                 //  isliye method ki help se data a raha hai method public hai or ye method child ko child class me
                                // nahi milega isliye ye jayegi parent class me
        //  yaha par bina . lagaye getSal ko kon call kar rha hai ye ek instance method hai ans - isko bhi bahi object call karga
        // jo getIncome ko kar rha hai yaha boss kar to rha hai call lekin ham baha boss.getSal() nahi likh sakte kyuki bo getIncome ka local
        // variable nahi hai to usko call nahi kar payegea
        return total;
    }


}
//getsal() ko ham super keyword laga kar bhi call kar sakte hai for saving time because pahle bo method child me search karegei than
//child me if super keyword ka use karenge to bo directly parent me jake dekhegi or if child or parent me same name ke method honge tab
//        calrification milega ki bo parent class ka method use kare  --> super.getSal()+bonus ye super ke benifit honge
//        or jaha super lagan cumplusory ho jayenge another super ke use case ham next example me dekhenge or in notes
