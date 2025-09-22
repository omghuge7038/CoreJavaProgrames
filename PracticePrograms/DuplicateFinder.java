package PracticePrograms;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateFinder {
        public static Set<Integer> findDuplicates(int[] arr) {
            Set<Integer> seen = new HashSet<>();
            return Arrays.stream(arr)
                    .boxed()
                    .filter(n -> !seen.add(n))
                    .collect(Collectors.toSet());
        }

        public static void main(String[] args) {
            int[] arr = {1, 2, 1, 3, 4, 4, 5};
            Set<Integer> duplicates = findDuplicates(arr);
            System.out.println("Duplicates: " + duplicates); // Outputs: [1, 4]
        }
    }



