package String;

public class ReverseStringBuilder12 {
    public static void main(String[] args) {
        String s = "Nandini";
        System.out.println(s);
        StringBuilder sb = new StringBuilder(s);
        // ese bhi string de sakte hai
        sb.reverse();
        System.out.println(sb);
        // desi jugad
        int i = 0, j= sb.length()-1;
        while(i<=j){
            char temp1 = sb.charAt(i);
            char temp2 = sb.charAt(j);
            sb.setCharAt(i, temp2);
            sb.setCharAt(j,temp1 );
            i++;j--;
        }
        System.out.println(sb);

        // fordelete
        sb.deleteCharAt(2);
        System.out.println(sb);
        //insert
        sb.insert(2,'a');
        System.out.println(sb);

        sb.delete(2,6); // 2 se 5 tak spelling delete kar dega
        // Collection.sort(sb); -->> does not work in it
    }
}