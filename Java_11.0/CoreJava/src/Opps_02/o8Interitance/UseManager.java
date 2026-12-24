package Opps_02.o8Interitance;

// Mentor Analysis: Inheritance demo ka driver: Manager object parent ke setEmp/getName aur apne setBonus/getIncome dono use karta hai.

public class UseManager {
    public static void main(String[] args) {
        // child ka object: parent + child dono ke methods milenge
        Manager boss = new Manager();
        // yaha hamne child class ka object banaye hai
        // parent ka method, child object se call ho raha hai
        boss.setEmp("Ashish", 500000.0);
        // method child me nahi milega to parent me jayegi
        boss.setBonus(250000.0);
        // child me mil jayega to parent me nahi jayegi


        System.out.println("Nmae of Manager :" + boss.getName());   // Ashsih , parent me jayegi

        // child ka method: salary + bonus = 750000.0
        System.out.println("Total income of manager :" + boss.getIncome());  // child me jayegi

    }
}

/*
IMPORTANT CONCEPTS
- Output: Name Ashish, Total income 750000.0 (500000 salary + 250000 bonus).
- Method lookup pehle child class me, na mile to parent me hota hai - setEmp/getName parent se, setBonus/getIncome child se aate hain.
- Edge case: Emp reference me Manager object rakh sakte ho (upcasting), par tab getIncome() call nahi hoga bina downcast ke kyunki wo sirf child me hai.

INTERVIEW QUESTIONS AND ANSWERS
Q1. Which methods come from parent and which from child here?
A1. setEmp and getName from Emp; setBonus and getIncome from Manager.
Q2. What is the total income printed?
A2. 750000.0, salary 500000 plus bonus 250000.
Q3. How does method lookup work in inheritance?
A3. It searches the object's class first, then moves up to parent classes.
Q4. Can an Emp reference point to a Manager object?
A4. Yes, by upcasting, but only Emp's methods are callable through that reference.
Q5. Why create a Manager object instead of Emp?
A5. Because bonus and getIncome exist only in Manager.
*/
