package Revision;

import java.util.Scanner;
public class StrongNumbers {
    private static int fact(int d) {
        int f = 1;
        for (int i = 1; i <= d; i++) f *= i;
        return f;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = in.nextInt(), sum = 0;
        int t = n;
        while (t > 0) {
            sum += fact(t % 10);
            t /= 10;
        }
        System.out.println(n + (sum == n ? " is" : " is not") + " a Strong Number.");
    }
}
