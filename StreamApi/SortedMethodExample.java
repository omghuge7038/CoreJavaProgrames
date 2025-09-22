package StreamApi;

import java.util.ArrayList;
import java.util.List;

public class SortedMethodExample {
    public static void main(String[] args) {
        List<String> country = new ArrayList<>();
        country.add("India");
        country.add("Pakistan");
        country.add("England");
        country.add("USA");
        country.add("Bangladesh");
        country.add("Austrolia");
        country.add("Chin");

        country.stream().sorted().forEach(System.out::println);


    }
}
