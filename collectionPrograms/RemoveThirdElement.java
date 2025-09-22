package collectionPrograms;

import java.util.ArrayList;

public class RemoveThirdElement {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Date");
        list.add("Elderberry");

        System.out.println("Orignal list:"+list);

        if(list.size()>3){
            list.remove(2);
            System.out.println("List after removing the third element:"+list);

        }else {
            System.out.println("The list doesn't have enough elemnt to remove the third one");
        }

    }
}
