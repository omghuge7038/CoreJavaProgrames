package HashMap;

import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {
        // Create a HashMap to store key-value pairs
        HashMap<Integer,String>map = new HashMap<>();
        //Adding key values pair
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");

        //Displaying the Hahmap
        System.out.println("Hashmap : " +map);

        map.putIfAbsent(4,"Grapes");
        System.out.println("Updated Hashmap is:"+map);

        //Accessing a value using Key
        System.out.println("Value for kay 2: " +map.get(2));

        //Removing a key value pair
        map.remove(3);
        System.out.println("After removing key 3: " +map);

        //Iterating through the hashmap
        System.out.println("Iterating through the hashmap");

        for (Integer key : map.keySet()) {
            System.out.println("key:"+key + ",Value:"+map.get(key));
        }
        //Cheaking a key is Exist
        System.out.println("Does key 1 exist ? " +map.containsKey(1));

        //Cheaking a value Exists
        System.out.println("Does the value 'Banana' is exists? " +map.containsValue("Banana"));

        //Getting the Size of Hashmap
        System.out.println("Size of Hashmap" +map.size());

        //if map is empty
        System.out.println("Is the map empty:"+map.isEmpty());

        //Clearing the Hashmap
        map.clear();
        System.out.println("After clearing the Hashmap "+map);
    }
}

