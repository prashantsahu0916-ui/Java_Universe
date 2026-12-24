package Opps_02.first12;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye static variable se auto-generated employee ID banana dikhata hai: har naye object ko agla number milta hai.
 */
/* wap to create a class called emp havving gllowing membrs:
1 id : to store emp id
2. name: to store emp name
3 sal: to store salary of emp
imp points :
id hsould be autogenrerated
it should start form 1 and then gradually incerement
there should not be any gap in id
also provide followng methods:
a paramertrized construdctor which should take only 2 arg: name, sal.
a method called showcount() to display number of emp working in the comp
a method called display to show emp data
 */

public class Emp12 {
  private  int  empid;
   private String empname;
    private  double salary;
    private  static int nextId =1; // jo sabke liye common hota hai usko static banate hai
    public Emp12( String empn, double s) {
        empname = empn;
        salary = s;
        empid = nextId++; // pehle current id mili, fir counter badha
    }
    public void show(){
        System.out.println("id= "+empid + " name= "+empname+ " salary= "+salary);
    }
    public void showNextId() { // static data instance method se bhi access ho sakta hai
        System.out.println("id of next emp will be :" + nextId);
    }
}

/*
IMPORTANT CONCEPTS:
- static nextId class-level hai: sab objects ke liye ek hi copy, isliye ID sequence banta hai. Instance fields (empid, empname, salary) har object ke alag hain.
- nextId++ post-increment hai: pehle value assign, fir increment. Pehle employee ko 1 milega.
- Comment me showcount() manga tha lekin code me showNextId() hai - naam/spec mismatch note karo.
- Thread-safety nahi hai: do threads ek saath object banayein to duplicate ID mil sakti hai; AtomicInteger ya synchronized chahiye hoga.
- Salary/name validation nahi hai (negative salary accept hogi).
- Static variable class load hone par initialize hota hai, object banne se pehle.
- Complexity O(1) per object.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Why is nextId declared static?
A1. Because it must be shared by all objects to generate a continuous sequence of IDs; an instance variable would reset for every object.
Q2. What ID does the first employee get and why?
A2. The first employee gets 1 because nextId starts at 1 and post-increment assigns before increasing.
Q3. Where is a static variable stored?
A3. In the method area / metaspace associated with the class, not inside each object on the heap.
Q4. Is this ID generation thread-safe?
A4. No. Concurrent object creation can produce duplicate IDs; AtomicInteger would make it thread-safe.
Q5. Can a static method access instance variables directly?
A5. No, a static method has no this reference, so it needs an object to access instance variables.
*/
