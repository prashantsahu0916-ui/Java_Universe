package Array2D;

// Mentor analysis: ArrayList ke andar ArrayList rakhkar 2D jaisi structure banayi gayi hai, jisme har row ki length alag ho sakti hai.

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

        // Ek nayi khaali row add ki gayi hai.
        arr.add(new ArrayList<>());    //add new list
        arr.get(arr.size()-1).add(3);   // new  bali array list jo last me add hui hai uspe element insert

        // Outer loop har row ko ek ArrayList ke roop me leta hai.
        for( ArrayList<Integer> ax : arr){
            for(int ele : ax){
                System.out.print(ele);          //through each loop
            }
            System.out.println();

        }
    }
    }

/*
 * IMPORTANT CONCEPTS
 * 1. ArrayList<ArrayList<Integer>> jagged structure hai: har row ki size alag ho sakti hai.
 * 2. Raw type ArrayList bina <> ke use hua hai; isse warnings aati hain aur type safety kam hoti hai, diamond <> better hai.
 * 3. arr.get(i).get(j) se row i, column j ka element milta hai.
 * 4. Traversal Time: O(total elements). Space: O(total elements).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you create a 2D list in Java?
 * Ans. I use ArrayList of ArrayList of Integer, where each inner list represents one row.
 *
 * Q2. How is it different from a 2D array?
 * Ans. Rows in a list of lists can have different lengths and can grow dynamically.
 *
 * Q3. Why should raw types be avoided?
 * Ans. Raw types lose compile-time type safety and can cause runtime errors.
 *
 * Q4. What is traversal complexity?
 * Ans. It is O(total number of elements).
 */
