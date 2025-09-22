package StreamApi;

import java.util.ArrayList;
import java.util.List;

public class MapExample1 {
    public static void main(String[]args){
        List<String> names = new ArrayList<>();
        names.add("Ajay");
        names.add("Amarjeet");
    names.add("Virat");
    names.add("Shreyash");

    names.stream().map(String ::length).forEach(System.out::println);

    }
}
