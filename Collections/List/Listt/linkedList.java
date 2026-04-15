package Collections.List.Listt;

import java.util.LinkedList;

public class linkedList {
    public static void main(String[] args) {
        LinkedList<String>list=new LinkedList<>();

        list.add("Ram");
        list.add("kumar");
        list.add("vimal");

        System.out.println(list);
        System.out.println(list.reversed());

        list.remove(1);
        System.out.println(list);

        System.out.println(list.get(0));
    }
}
