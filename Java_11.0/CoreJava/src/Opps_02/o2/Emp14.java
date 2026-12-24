package Opps_02.o2;

// Mentor Analysis: Static counter nextId se auto-increment empid; finalize() me --nextId karke id wapas dene ki koshish (unreliable tareeka).

public class Emp14 {
    private  int  empid;
    private String empname;
    private  double salary;
    private  static int nextId =1; // jo sabke liye common hota hai usko static banate hai
    public Emp14( String empn, double s) {
        empname = empn;
        salary = s;
        // pehle current id assign, phir counter badhao (post-increment)
        empid = nextId++;
    }
    public void show(){
        System.out.println("id= "+empid + " name= "+empname+ " salary= "+salary);
    }
    // static method sirf static nextId ko directly dekh sakta hai
    public static void showNextId() {
        System.out.println("id of next emp will be :" + nextId);
    }
    @Override
    // GC ke time chalne wala purana hook - bharosa mat karo (neeche note)
    protected void finalize(){
        --nextId;

    }


}

/*
IMPORTANT CONCEPTS
- nextId static hai isliye sab Emp14 objects ek hi counter share karte hain; empid har object ka alag (instance) hai. Constructor O(1).
- BUG/RISK: finalize() unreliable hai - kab chalega, chalega bhi ya nahi, guarantee nahi; Java 9+ me deprecated hai aur naye Java me removal ke liye marked hai. Production me kabhi use mat karo.
- finalize me --nextId khatarnak hai: GC order fix nahi, id duplicate/reuse ho sakti hai, aur object resurrect bhi ho sakta hai. Sahi tareeka: id kabhi reuse mat karo, ya explicit close()/try-with-resources (AutoCloseable) use karo.
- Thread-safety nahi hai: do thread ek saath object banayein to nextId++ race condition se duplicate id de sakta hai; AtomicInteger/synchronized chahiye hoga.
- showNextId() bina object ke Emp14.showNextId() se call ho sakta hai kyunki static hai.

INTERVIEW QUESTIONS AND ANSWERS
Q1. Why is nextId static?
A1. So all objects share one counter and each new employee gets the next unique id.
Q2. Why is finalize() unreliable?
A2. The GC may run it late or never, its order is unspecified, and it is deprecated; never use it for important cleanup.
Q3. What should be used instead of finalize()?
A3. Explicit cleanup such as close() with try-with-resources / AutoCloseable, or Cleaner for rare cases.
Q4. Is nextId++ thread-safe?
A4. No, it is a read-modify-write race; use AtomicInteger.incrementAndGet() for concurrent id generation.
Q5. Can a static method access empname directly?
A5. No, empname is per-object; a static method needs an object reference to access it.
*/
