package Opps_02.first08;

public class UseCopyConstructor08 {
    public static void main(String[] args) {
        CopyConstructor08 obj1 = new CopyConstructor08();
        obj1.setData(1,2);
        System.out.println("Before increment");
        obj1.showData();
        CopyConstructor08 obj2 = new CopyConstructor08();
        obj2.incrementData(obj1);
        System.out.println("After increment");
        obj1.showData();
    }
}
