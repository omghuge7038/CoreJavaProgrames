package collectionPrograms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Manin2 {
    public static void main(String[] args) {
        ArrayList <Integer> myNumbers = new ArrayList<>();
        myNumbers.add(10);
        myNumbers.add(22);
        myNumbers.add(29);
        myNumbers.add(99);
        myNumbers.add(100);
        myNumbers.add(198);
        myNumbers.add(76);
        myNumbers.add(500);
        Collections.sort(myNumbers);
        for (int i : myNumbers){
            System.out.println(i);

        }
        myNumbers.size();
        System.out.println("Size of myArraylist is :" +myNumbers.size());
    }
}
