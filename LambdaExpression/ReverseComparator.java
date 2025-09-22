package LambdaExpression;

// Use a lambda expression to create a reverse comparator

import org.w3c.dom.Element;
import org.w3c.dom.html.HTMLAppletElement;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ReverseComparator {
    public static void main(String[] args) {

        // Pass a reverse comparator to TreeSet() via a lambda expression
        TreeSet<String> ts = new TreeSet<String>((astr,bstr)->bstr.compareTo(astr));
        ts.add("A");
        ts.add("B");
        ts.add("C");
        ts.add("D");
        ts.add("E");
        ts.add("F");

        //Display the elements
        for (String Element :ts)
            System.out.println(Element + " ");


        System.out.println();
    }

}
