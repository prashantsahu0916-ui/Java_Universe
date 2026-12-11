package String;

import java.sql.SQLOutput;

public class Plus {
    public static void main(String[] args) {
        String a = "bhakti";
        a += "hi shakti hai";
        System.out.println(a);
        a += 10;
        System.out.println(a);
        a += 'T';
        System.out.println(a);
        a += '\n';
        a += 'l';
        System.out.println(a);

        // if we add integer in string it becoms all string

        //sout("prashant"+10+20) print hoga prashant1020 --> left to right rule
        System.out.println("krutika" + (10 + 20));
        System.out.println("krutika" + 10 + 20);
        System.out.println(10 + "krutika" + 20);
        System.out.println(10 + 20 + "krutika");
//        System.out.println(20+'A'+"krutika"); char or int me int hota hai
    }
}
