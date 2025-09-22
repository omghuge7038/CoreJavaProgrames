package LambdaExpression;

public class StringContainOnlyAlpha {
    public static boolean isstringOnlyAlphabet(String str)
    {
        return (
                (str != null) && (!str.equals(""))
                && (str.chars().allMatch(Character :: isLetter))
                );
    }

    public static void main(String[] args) {
        System.out.println("Test case 1:");
        String str1 = "GeekforGeeks";
        System.out.println("Input: "+str1);

        System.out.println("Output : "+isstringOnlyAlphabet(str1));
        

        System.out.println("Test case 2 : ");
        String str2 = "GeekforGeek4" ;
        System.out.println("Input :"+str2);
        System.out.println("Output :"+isstringOnlyAlphabet(str2));

        System.out.println("Case 3");
        String str3 = null;
        System.out.println("Input: "+str3);
        System.out.println("Output:"+isstringOnlyAlphabet(str3));

        System.out.println("Case 4");
        String str4 = "" ;
        System.out.println("Input: "+str4);
        System.out.println("Output: "+isstringOnlyAlphabet(str4));
    }
}
