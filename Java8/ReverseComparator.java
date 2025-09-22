package Java8;

import java.util.TreeSet;

public class ReverseComparator {
    public static void main(String[]args){
        TreeSet<String> ts = new TreeSet<String>((aStr,bStr)->bStr.compareTo(aStr));
        ts.add("A");
        ts.add("B");
        ts.add("C");
        ts.add("D");
        ts.add("E");
        ts.add("F");
        ts.add("G");

        for (String Element :ts){
            System.out.println(Element + " ");
            //System.out.println();
        }


    }
}
