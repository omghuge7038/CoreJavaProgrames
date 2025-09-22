package PracticePrograms;

public class LeapYear {
    public static boolean isLeapYear(int year) {
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                // Century-year must be divisible by 400
                return year % 400 == 0;
            } else {
                // Non-century divisible by 4 → leap year
                return true;
            }
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        int[] testYears = {1900, 2000, 2024, 2100};
        for (int year : testYears) {
            System.out.println(year + " → " +
                    (isLeapYear(year) ? "Leap year" : "Not a leap year"));
        }
    }
}

