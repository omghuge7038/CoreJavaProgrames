package LambdaExpression;
//Using lambda expression in place of comparator object
// for defining our own sorting in collections.

import java.util.ArrayList;
import java.util.Collections;

public class Sorting {
    public static void main(String[] args) {
        ArrayList<Integer> a1= new ArrayList<Integer>();
        a1.add(205);
        a1.add(102);
        a1.add(98);
        a1.add(275);
        a1.add(275);
        a1.add(203);
        System.out.println("Element of the Arraylist " +
                " Before sorting : " +a1);

        // using lambda expression in place of comparator
        // object
        Collections.sort(a1, (o1, o2) -> (o1 > o2) ? -1 : (o1 < o2) ? 1:0 );

        System.out.println("\"Elements of the TreeSet after\" + \n" +
                "                                        \" sorting are: \" + h");

    }

}
