package String;

public class StringBufferExample {
    public static void main(String[]args){
        StringBuffer stringBuffer = new StringBuffer("Hello");
        stringBuffer.append(" World ");
        System.out.println("After Append : " + stringBuffer);
        stringBuffer.insert(6,"java ");
        System.out.println("After insert : " +stringBuffer);
        stringBuffer.replace(6,10 ,"Awesome");
        System.out.println("After replace : "+stringBuffer);
        stringBuffer.delete(14,19);
        System.out.println("After delete : " + stringBuffer);
        stringBuffer.reverse();
        System.out.println("After Reverse : " +stringBuffer);
    }
}
