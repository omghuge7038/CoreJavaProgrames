package StreamApi;

import java.util.ArrayList;
import java.util.List;

public class AnyMatchMethodExample1 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Virat" );
        names.add("Rohit");
        names.add("Shami");
        names.add("Gill");
        names.add("Rajat");
        names.add("Siraj");
        names.add("Varun");

        if(names.stream().anyMatch((String name) -> name.length() == 5))
        {
            System.out.println("These is name exist with 5 letter");
        }


    }
}