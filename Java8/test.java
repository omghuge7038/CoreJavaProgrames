package Java8;

import java.util.Arrays;
import java.util.List;

public class test {
    public static void main(String[] args) {
        List<Integer>list= Arrays.asList(1,2,2,2,3,4,5);

        list.stream().distinct().forEach(System.out::println);

    }
}
