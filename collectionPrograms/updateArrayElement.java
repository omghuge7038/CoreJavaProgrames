package collectionPrograms;

import java.util.ArrayList;

public class updateArrayElement {
    public static void main(String[]args){
        // Create an ArrayList to store colors
        ArrayList<String> colors = new ArrayList<>();

        // Add colors to the ArrayList
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Purple");

        // Print the orignal ArrayList
        System.out.println("Orignal Arrylist: " +colors);

        // Specify the index and the new element to update
        int index = 2; //update element at index 2
        String newElement = "Orange";
        colors.set(index,newElement);

        //print updated Arraylist
        System.out.println("Updated ArrayList:"+colors);
    }

}
