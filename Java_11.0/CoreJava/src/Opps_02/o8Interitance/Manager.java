package Opps_02.o8Interitance;

// Mentor Analysis: Child class Manager extends Emp: apna bonus + parent ki salary getter se lekar total income.

// extends: Manager ko Emp ke public methods inherit ho gaye
public class Manager extends Emp {
    private double bonus;

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    public double getIncome() {
        double total;
       // getSal() parent se aaya, bonus apna hai - dono jod do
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

/*
IMPORTANT CONCEPTS
- getSal() bina object ke call ho raha hai kyunki ye isi object (boss) par chal raha hai - compiler ise this.getSal() samajhta hai; super.getSal() likhne se seedha parent me search hota hai.
- Private sal directly nahi mil sakta, isliye getter zaroori hai; agar kal Manager apna getSal() override kar de to this.getSal() child wala aur super.getSal() parent wala chalega - yehi farak interview me puchte hain.
- Edge case: setEmp/setBonus na call karo to income 0.0 aayegi; negative bonus/salary par koi check nahi hai.
- Neeche diye gaye Hinglish super wale notes waise hi rakhe gaye hain.

INTERVIEW QUESTIONS AND ANSWERS
Q1. What does extends mean?
A1. Manager inherits the accessible members of Emp, establishing an IS-A relationship.
Q2. Why use getSal() instead of accessing sal directly?
A2. sal is private in Emp, so the child must use the public getter.
Q3. this.getSal() vs super.getSal()?
A3. this starts lookup in the current class (respecting overrides); super starts in the parent class.
Q4. What is the IS-A relationship here?
A4. A Manager IS-A Emp, so a Manager object can be used wherever an Emp is expected.
Q5. Can Manager override getSal()?
A5. Yes, and then this.getSal() would call Manager's version unless super is used.
*/
