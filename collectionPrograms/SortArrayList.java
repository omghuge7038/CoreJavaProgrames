package collectionPrograms;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class SortArrayList {
    public static void main(String[] args) {
        ArrayList<String>  list= new ArrayList<>();
        list.add("India");

        list.add("USA");
        list.add("Pakistan");
        list.add("Afg");
        System.out.println("Orignal list:"+list);

        Collections.sort(list);
        System.out.println("Sorted list:"+list);
    }
}
