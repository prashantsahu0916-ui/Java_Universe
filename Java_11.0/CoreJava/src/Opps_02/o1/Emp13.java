package Opps_02.o1;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye Emp12 jaisa hi hai, bas finalize() add hai jo object destroy hone par nextId ghata deta hai - lekin ye unreliable hai.
 */

public class Emp13 {
    private  int  empid;
    private String empname;
    private  double salary;
    private  static int nextId =1; // jo sabke liye common hota hai usko static banate hai
    public Emp13( String empn, double s) {
        empname = empn;
        salary = s;
        empid = nextId++;
    }
    public void show(){
        System.out.println("id= "+empid + " name= "+empname+ " salary= "+salary);
    }
    public void showNextId() {
        System.out.println("id of next emp will be :" + nextId);
    }
    @Override
    protected void finalize(){ // GC bulata hai, hum direct call nahi karte (aur karna bhi nahi chahiye)
        --nextId; // WARNING: ID reuse ka risk, neeche concepts dekho

    }


}

/*
IMPORTANT CONCEPTS:
- finalize() deprecated hai (Java 9 se) aur Java 18+ me removal ke liye marked hai. Is par bharosa bilkul mat karo.
- GC kab chalega, finalize chalega bhi ya nahi - koi guarantee nahi. Program khatm hone par finalize chale bina bhi JVM band ho sakta hai.
- BUG: --nextId se ID reuse ho sakti hai. Agar beech wala employee destroy ho aur naya bane, to duplicate/gap wala ID mil sakta hai, jo original requirement (no gap, unique) todta hai.
- finalize me exception aaye to ignore ho jata hai; object finalize ke andar khud ko resurrect bhi kar sakta hai.
- Sahi tareeka: ID kabhi reuse mat karo; resource cleanup ke liye try-with-resources / AutoCloseable ya Cleaner API use karo.
- Complexity O(1), lekin timing unpredictable hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is finalize() in Java?
A1. It is a method the garbage collector may call before reclaiming an object, but it is deprecated and unreliable.
Q2. Why should we not depend on finalize()?
A2. There is no guarantee when, or even whether, it will run, so cleanup logic placed there may never execute.
Q3. What bug does decrementing nextId in finalize create?
A3. It can cause ID reuse or duplicates, breaking the uniqueness of employee IDs.
Q4. What is the modern alternative to finalize?
A4. Use try-with-resources with AutoCloseable, or the Cleaner API for last-resort cleanup.
Q5. Can we call finalize() manually?
A5. Technically yes since it is just a method, but it does not trigger garbage collection and should never be done.
*/
