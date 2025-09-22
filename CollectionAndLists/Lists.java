package CollectionAndLists;

import java.util.ArrayList;

public class Lists {
    public static void main(String[]args){
//        int a[] = new int[10];
        ArrayList<Integer>  list = new ArrayList<>();
//        ArrayList<Integer> list2 = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(1);
        System.out.println(list);
        System.out.println(list.get(0));
        list.set(1, 200);

        list.add(2,1000);
        System.out.println(list);
        list.remove(1);
        System.out.println(list);

        System.out.println(list.indexOf(1));

//        list2.add(1);
//        list2.add(2);
//        list2.add(3);
//
//        System.out.println(list);
//        System.out.println(list.size());
//
//        System.out.println(list.contains(20));
//
////        list.remove(1);
//        System.out.println(list);

//        list.remove(Integer.valueOf(1));
//        System.out.println(list);

//        list.addAll(list2);
//        System.out.println(list);

//        list.removeAll(list);





    }
}
