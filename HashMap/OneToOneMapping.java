package HashMap;

import java.util.HashMap;
import java.util.HashSet;

public class OneToOneMapping {
    public static void main(String[]args){
        int[] domain = {1,2,3};
        char[] Codomain= {'a','b','c'};

        //Perform one to one mapping
        if (domain.length != Codomain.length){
            System.out.println("Cannot create a one to one mapping : Size mismatch.");
        return;
        }
        HashMap<Integer,Character> mapping = new HashMap<>();
        HashSet<Character> usedvalue = new HashSet<>();
     for (int i= 0; i<domain.length;i++){
         if (usedvalue.contains(Codomain[i])){
             System.out.println("Not a one to one mapping .Duplicate value." +domain[i]);
             return;
         }
         mapping.put(domain[i],Codomain[i]);
         usedvalue.add(Codomain[i]);
     }
     System.out.println("One to One maping created succesfully:");
     for (int key : mapping.keySet()){
         System.out.println(key +" -> " +mapping.get(key));
     }

    }
}
