package String;

public class _Printallsubrings {  //10
    public static void main(String[] args) {

        String str = "Nandini";
       for(int i=0; i<str.length(); i++){
           for(int j=i+1; j<str.length()+1; j++){
               System.out.print(str.substring(i,j)+" ");
           }
           System.out.println( );
        }
    }
}
