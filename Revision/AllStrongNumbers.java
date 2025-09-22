package Revision;

public class AllStrongNumbers {
    public static int factorial(int d) {
        int f = 1;
        for (int i = 1; i <= d; i++) f *= i;
        return f;
    }

    public static boolean isStrong(int n) {
        int sum = 0, t = n;
        while (t > 0) {
            sum += factorial(t % 10);
            t /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100000; i++) {
            if (isStrong(i)) {
                System.out.println(i);
            }
        }
    }
}
