package Array2D;

import java.util.ArrayList;

public class ArrayList_08 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        ArrayList<Integer> b = new ArrayList();
        b.add(8);
        b.add(2);
        b.add(3);
        b.add(9);
        ArrayList<Integer> c = new ArrayList();
        c.add(1);
        c.add(2);
        c.add(3);
        c.add(4);

        ArrayList<ArrayList<Integer>> arr = new ArrayList();
        arr.add(a);
        arr.add(b);
        arr.add(c);

//        System.out.println(arr);     // one way DIRECT


//       for(int i = 0; i<arr.size();i++){
//           for(int j=0;j<arr.get(i).size();j++){
//               System.out.print(arr.get(i).get(j)+" ");      // GERNAL WAY
//           }
//           System.out.println();
//       }

        arr.add(new ArrayList<>());    //add new list
        arr.get(arr.size()-1).add(3);   // new  bali array list jo last me add hui hai uspe element insert

        for( ArrayList<Integer> ax : arr){
            for(int ele : ax){
                System.out.print(ele);          //through each loop
            }
            System.out.println();

        }
    }
    }
