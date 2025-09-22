package StreamApi;

import java.util.ArrayList;
import java.util.List;

public class SkipExample {
    public static void main(String[]args){
        List<String> names = new ArrayList<>();
        names.add("Ajay");
        names.add("Vijay");
        names.add("Akash");
        names.add("Varad");
        names.add("Vikas");

        names.stream().skip(2).forEach(System.out::println);
    }
}
