package Opps_02.first12;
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
        empid = nextId++;
    }
    public void show(){
        System.out.println("id= "+empid + " name= "+empname+ " salary= "+salary);
    }
    public void showNextId() {
        System.out.println("id of next emp will be :" + nextId);
    }
}
