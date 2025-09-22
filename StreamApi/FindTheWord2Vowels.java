package StreamApi;

import java.util.Arrays;

public class FindTheWord2Vowels {
    public static void main(String[] args) {
        String s= "I am learning Stream API in java";
        Arrays.stream(s.split(" ")).filter(x->x.replaceAll("[^aeiouAEIOU]", "").length()==2)
                .forEach(System.out::println);
    }
}
