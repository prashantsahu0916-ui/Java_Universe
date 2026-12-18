package Opps_02.first08;

public class CopyConstructor08 {
    private int x ;
    private int y;
    public void setData(int i, int j) {
        x = i;
        y = j;
    }
    public void showData(){
        System.out.println(x+","+y);
    }
    public void incrementData(CopyConstructor08 p){
        p.x++;
        p.y++;
    }
}
