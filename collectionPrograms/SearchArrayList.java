package collectionPrograms;

import java.util.ArrayList;
import java.util.Scanner;

public class SearchArrayList {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();
        list.add("Red");
        list.add("Blue");
        list.add("Green");
        list.add("Yellow");
        list.add("Purple");
        System.out.println("Arraylist: "+list);
        System.out.println("Enter the element to search:");
        String searchelement= scanner.nextLine();

        if (list.contains(searchelement)){
            int index = list.indexOf(searchelement);
            System.out.println("Element "+searchelement + "Found at index:"+index);

        }else {
            System.out.println("Element "+searchelement + "not found in the list");

        }
        scanner.close();
    }
}