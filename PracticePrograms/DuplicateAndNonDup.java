package PracticePrograms;

public class DuplicateAndNonDup {
    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 5, 6, 6, 7, 2, 8};

        System.out.print("Duplicate elements: ");
        for (int i = 0; i < arr.length; i++) {
            boolean printed = false;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    printed = true;
                    break;
                }
            }
            // mark so non-duplicate pass ignores this
            if (printed) arr[i] = Integer.MIN_VALUE;
        }

        System.out.println();

        System.out.print("Non-duplicate elements: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == Integer.MIN_VALUE) continue;
            boolean isDuplicate = false;
            for (int j = 0; j < arr.length; j++) {
                if (i != j && arr[i] == arr[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
