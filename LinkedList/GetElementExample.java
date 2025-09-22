package LinkedList;

import java.util.LinkedList;
import java.util.Objects;

public class GetElementExample {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<Integer>();
        for (int i=0; i<=20; i++)
        {
            if(i % 2 ==0)
                list.add(i);
        }
        Object FirstEvenNumber = list.getFirst();
        System.out.println("Firest even number :"+FirstEvenNumber);
        Object LastEvenNumber =list.getLast();
        System.out.println("Last even number: "+LastEvenNumber);
        Object getelement = list.get(5);
        System.out.println("Even number at Index 5: "+getelement);
    }
}