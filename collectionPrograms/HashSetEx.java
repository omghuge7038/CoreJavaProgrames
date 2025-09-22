package collectionPrograms;


import java.util.HashSet;

public class HashSetEx {
    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<Integer>();
        numbers.add(12);
        numbers.add(22);
        numbers.add(44);
        numbers.add(66);

        for (int i = 1; i <= 50; i++) {
            if (numbers.contains(i)) {
                System.out.println(i + " was found in the set");
            } else {
                System.out.println(i + " Not found in the set");
            }
        }
    }
}