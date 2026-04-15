package Collections.List.Listt;

import java.util.ArrayList;

public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(10);

        System.out.println(list);

        list.remove(1);
        System.out.println(list);

        System.out.println(list.get(1));
        System.out.println(list.indexOf(30));


        ArrayList<String> list2=new ArrayList<>();
            list2.add("Ram");
            list2.add("som");
            list2.add("jon");

        System.out.println(list2);


        System.out.println(list2);
        list2.remove(1);
        System.out.println(list2.get(1));




    }
}
