package Revision;

import java.util.Scanner;
public class BinToDec {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter binary (e.g. 1011): ");
        long bin = in.nextLong();
        int dec = 0, base = 1;
        for (; bin > 0; bin /= 10) {
            int d = (int)(bin % 10);
            dec += d * base;
            base *= 2;
        }
        System.out.println("Decimal = " + dec);
    }
}

