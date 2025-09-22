package Revision;

import java.util.Scanner;

import java.util.Scanner;
public class ArmStrongCheak {
    public static boolean isArmstrong(int n) {
        int temp = n, sum = 0, digits = String.valueOf(n).length();
        while (temp > 0) {
            int d = temp % 10;
            sum += Math.pow(d, digits);
            temp /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = s.nextInt();
        System.out.println(n + (isArmstrong(n) ? " is " : " is not ") + "an Armstrong Number.");
    }
}