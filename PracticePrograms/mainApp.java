package PracticePrograms;

public class mainApp {
    public static void main(String[] args) {
        int i = 1;

        System.out.println("Odd numbers from 1 to 50:");

        while (i <= 50) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
            i++;
        }
    }
}

