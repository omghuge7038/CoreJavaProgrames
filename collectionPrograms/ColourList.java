//Write a Java program to create an array list, add some colors (strings)
//and print out the collection.
package collectionPrograms;

import java.util.ArrayList;

public class ColourList {
    public static void main(String[]args){
        // Create an ArrayList to store colors
        ArrayList<String> colors = new ArrayList<>();

        // Add colors to the ArrayList
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Purple");

        // Print the ArrayList
        System.out.println("Colors in the list: " +colors);
    }
}
