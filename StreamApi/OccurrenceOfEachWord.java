package StreamApi;
//Given a sentence ,Find out the occurence of each word

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccurrenceOfEachWord {
    public static void main(String[] args) {
        String s = " I am learning Sytreams API in java java";
        Map<String,Long> ans = Arrays.stream(s.split(" "))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(ans);
    }
}
