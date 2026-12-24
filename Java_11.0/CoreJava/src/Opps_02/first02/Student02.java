package Opps_02.first02;

// Mentor analysis (Hinglish): Student01 jaisi hi class, bas grade (char) ki jagah name (String) hai.
// String field ka default value null hota hai, yaad rakho.

public class Student02 {

        private double per;
        private int roll;
        // Mentor: String ek class hai, isliye default value null
        private String name;
        // Mentor: parameter g naam ka hai par value name me jaati hai - naam confusing hai
        public void setStudet(int r , String g, double p){
            roll = r;
            name = g;
            per = p;
        }
        public void showStudent(){
            System.out.println("roll = "+roll+", Name = "+name+",per = "+per);
        }
    }



/*
IMPORTANT CONCEPTS:
- String reference type hai; set na karo to name null print hoga, NullPointerException tabhi aayega jab name par method call karo (jaise name.length()).
- Parameter ka naam g purani grade wali file se copy lagta hai - kaam sahi hai par readability kharab hai; this.name = name jaisa naming + this keyword behtar practice hai.
- Encapsulation wahi hai: private fields, public setter/show. Validation ab bhi nahi hai (khali name, negative per chalega).
- Char vs String: char ek character (primitive), String characters ka sequence (object, immutable).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is the default value of a String field?
A1. null, because String is a reference type.
Q2. Difference between char and String?
A2. char is a primitive holding one character; String is an immutable object holding a sequence of characters.
Q3. What is the this keyword used for?
A3. It refers to the current object, commonly to distinguish fields from parameters with the same name.
Q4. When does a null String cause NullPointerException?
A4. When a method is called on it, such as name.length(); merely printing it shows null.
Q5. Is String immutable?
A5. Yes, once created its content cannot change; operations create new String objects.
*/
