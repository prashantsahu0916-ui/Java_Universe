package Opps_02.o8Interitance;

// Mentor Analysis: Inheritance ka parent class: private name/sal, public setter/getter se controlled access (encapsulation).

public class Emp {
    // private: child class bhi directly access nahi kar sakti
    private String name;
    private double sal;

    // setter: bahar se value set karne ka controlled rasta
    public void setEmp(String name,double sal){
        this.name=name;
        this.sal=sal;
    }

    public String getName() {
        return name;
    }

    // getter: private sal ko padhne ka rasta, Manager yahi use karega
    public double getSal() {
        return sal;
    }
}

/*
IMPORTANT CONCEPTS
- Private fields child class (Manager) ko inherit to hote hain (object me hote hain) par directly access nahi hote; getter/setter hi rasta hai.
- Encapsulation: data private, access public methods se - kal ko validation lagana ho to setter me lag sakta hai (abhi koi validation nahi hai, negative salary bhi chalegi).
- Default constructor implicit hai; setEmp() na call karo to name null aur sal 0.0 rahega.
- Package naam 'o8Interitance' spelling me galat hai (Inheritance) par teeno files me same hai isliye code chalega.

INTERVIEW QUESTIONS AND ANSWERS
Q1. Why make fields private in a parent class?
A1. For encapsulation; child and outside code access them through getters/setters, keeping control with the parent.
Q2. Are private members inherited?
A2. They exist in the child object but are not directly accessible in the child class.
Q3. What is encapsulation?
A3. Hiding internal state and exposing controlled access through public methods.
Q4. What values do name and sal have before setEmp is called?
A4. null and 0.0, the default values.
Q5. Setter vs constructor for initialization?
A5. Constructors ensure a valid object at creation; setters allow later change but risk a half-initialized object.
*/
