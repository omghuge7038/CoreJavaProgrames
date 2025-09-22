package collectionPrograms;

import java.util.ArrayList;

public class InsertAtFirstPosition {
    public static void main(String[]args){
        ArrayList<String> cricketer = new ArrayList<>();
        cricketer.add("kohli");
        cricketer.add("Rohit");
        cricketer.add("Rajat");
        cricketer.add("Surya");
        cricketer.add("Axar");

        System.out.println("Orignal Arraylist : "+cricketer);

        cricketer.add(0,"Virat");
        System.out.println("ArrayList after inserting 'Virat' at the first position:"+cricketer);

        int index =2;
        String element =cricketer.get(index);
        System.out.println("Element at the index "+index +": " +element);




    }
}
