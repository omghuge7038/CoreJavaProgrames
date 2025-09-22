package Revision;

import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a base");
        int base = sc.nextInt();
        System.out.println("Enter a exponent");
        int exp= sc.nextInt();

        long result = 1;
        for (int i =1; i<=exp;i++){
            result *= i;

        }
        System.out.println(base+ " raised to power of " + exp + " is " + result);
    }
}
