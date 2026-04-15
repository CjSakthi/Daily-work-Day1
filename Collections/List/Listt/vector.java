package Collections.List.Listt;

import java.util.Vector;

public class vector {
    public static void main(String[] args) {
        Vector<Integer>list=new Vector<>();

        list.add(10);
        list.add(30);
        list.add(50);
        list.add(10);

        System.out.println(list);

        System.out.println(list.remove(1));

        System.out.println(list.reversed());
    }
}
