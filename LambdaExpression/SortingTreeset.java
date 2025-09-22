package LambdaExpression;

import java.util.TreeSet;

public class SortingTreeset {
    public static void main(String[] args) {
        TreeSet<Integer> h = new TreeSet<Integer>((o1, o2) -> (o1>o2) ? -1 :(o2>o1)?1 :0);
        h.add(400);
        h.add(670);
        h.add(100);
        System.out.println(h);
    }
}
