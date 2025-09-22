package PracticePrograms;

public class PalindromeForLoop {
    public static void main(String[] args) {
        String s = "Level";
        String Orignal = s;
        String lower =s.toLowerCase();
        boolean isPalindrome = true;
        int n= lower.length();

        for (int i = 0; i<n/2;i++){
            if (lower.charAt(i) !=lower.charAt(n-1-i)){
                isPalindrome = false;
                break;
            }
        }
        if (isPalindrome){
            System.out.println('"' + Orignal + "\" is a palindrome.");
        } else {
            System.out.println('"' + Orignal + "\" is a not a palindrome.");
        }
    }
}
