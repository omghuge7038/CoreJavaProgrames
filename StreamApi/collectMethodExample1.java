package StreamApi;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class collectMethodExample1 {
    public static void main(String[]args){
        List<String> names = new ArrayList<>();
        names.add("Virat");
        names.add("Rohit");
        names.add("Shami");
        names.add("Gill");
        names.add("Rajat");
        names.add("Siraj");
        names.add("Varun");

       List<String> firest3names = names.stream().limit(3).collect(Collectors.toList());
        System.out.println(firest3names);

    }
}
