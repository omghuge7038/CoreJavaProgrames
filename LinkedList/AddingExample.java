package LinkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class AddingExample {
    public static void main(String[] args) {
        // Create a LinkedList object.
        LinkedList list= new LinkedList();

        // Call add() method for adding Heterogeneous elements using reference variable list.
list.add("One");
list.add(2);
list.add(null);
list.add("Four");
System.out.println("Initial linkedList Order: " +list);

// Adding an element specified in the linked list.
list.add(3,"Three");

// Adding an element at the first position of list using addFirst() method of Deque interface.
System.out.println("LinkedList elements after adding the firest elements");
list.addFirst("zero");
        System.out.println(list);

        // Adding an element at the end of the list using addLast() method of Deque interface.
System.out.println("LinkedList after the adding the last elements");
list.addLast("Five");
System.out.println(list);

// Adding all elements from existing ArrayList collection to the end of the LinkedList.
// Create an ArrayList object.
        ArrayList a1 = new ArrayList();
        a1.add("Six");
        a1.add(7);
        a1.add("Eight");

       // Call addAll() method to add all elements to the end of the linked list.
        list.addAll(a1);
        System.out.println("LinkedList after adding all elements from Arraylist");
        System.out.println(list);

        // Adding all elements from an existing Vector collection at the specified position of LinkedList.
        Vector v = new Vector();
        v.add(7.5);
        v.add(7.8);
        list.addAll(9,v);
        System.out.println("LinkedList elements after adding all elements from vector");
        System.out.println(list);


    }
}

