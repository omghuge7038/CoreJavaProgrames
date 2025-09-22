package StreamApi;

import java.util.*;

public class SecondHighest {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 45, 67, 89, 34, 89, 12);
        int secondHighest = nums.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(-1);
        System.out.println("Second Highest: " + secondHighest);
    }
}
