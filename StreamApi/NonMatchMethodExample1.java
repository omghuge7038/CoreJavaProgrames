package StreamApi;

import java.util.ArrayList;
import java.util.List;

public class NonMatchMethodExample1 {
    public static void main(String[]args){
        List<String> names = new ArrayList<>();
        names.add("Aj");
        names.add("Vijay");
        names.add("Rushi");
        names.add("Amit");

      if ( names.stream().noneMatch((String name)->name.length() ==2)){
            System.out.println("There is no 2 later name");
        }
    }
}
