package Opps_02.o6;

// Mentor Analysis: 'this' keyword demo: parameter aur instance variable ka naam same ho to this. se farak clear hota hai.

public class Emp {
    private int id;
    private String name;
    private double salary;
//    public Emp(int id, String name, double salary) { // java recomend karti hai ki constructor ke
//    parameter me same name rakho as instande variable
    // is good programming practice but when we intialize java gets confused which is isntance variale
    // or which is parameter and it will intialize as
    //defulat value below
     // String = String; // value null
     // name = name;   // 0
    // salary = salary //0.0
//    }


    // help of this we can celarify
    public Emp(int id, String name, double salary) {
        // left wala object ka id, right wala parameter id
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public void show() {
        System.out.println("ID: "+id+" name: "+name+" salary: "+salary);
    }
}
 class UseEnp{
    public static void main(String[] args) {
        // constructor se teeno values ek saath set ho gayi
        Emp emp = new Emp(1,"Jack",20000);
        emp.show();
    }
 }

/*
IMPORTANT CONCEPTS
- Bina this ke name = name; likhne se parameter khud ko hi assign hoga aur instance variable default (0/null/0.0) reh jayega - upar commented notes yahi samjhate hain.
- Parameter ka naam instance variable jaisa rakhna good practice hai, bas this. lagana zaroori hai (shadowing).
- show() me id/name/salary bina this ke bhi chalega kyunki wahan koi local variable in naamo ko shadow nahi kar raha; this.id likhna bhi sahi hota.
- Edge case: salary negative ya name null par koi validation nahi hai. Class ka naam UseEnp spelling me galat hai (UseEmp) par code chalega.

INTERVIEW QUESTIONS AND ANSWERS
Q1. What is the 'this' keyword?
A1. A reference to the current object on which the method or constructor is invoked.
Q2. What is variable shadowing?
A2. When a parameter or local variable has the same name as an instance variable, hiding it unless this. is used.
Q3. What happens if you write name = name in the constructor?
A3. The parameter assigns to itself and the instance variable stays at its default value.
Q4. Can 'this' be used in a static method?
A4. No, static methods have no current object.
Q5. Other uses of this?
A5. this() for constructor chaining, passing current object as an argument, and returning this for method chaining.
*/
