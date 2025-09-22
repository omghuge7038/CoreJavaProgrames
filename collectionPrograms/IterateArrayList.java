package collectionPrograms;

import java.util.ArrayList;
import java.util.Iterator;


public class IterateArrayList {
        public static void main(String[]args){
            // Create an ArrayList to store colors
            ArrayList<String> colors = new ArrayList<>();

            // Add colors to the ArrayList
            colors.add("Red");
            colors.add("Blue");
            colors.add("Green");
            colors.add("Yellow");
            colors.add("Purple");

            // Print using an iterator
            System.out.println("\n Using iterator");
            Iterator<String> iterator = colors.iterator();
            while (iterator.hasNext()){
                System.out.println(iterator.next());
            }
        }
    }

