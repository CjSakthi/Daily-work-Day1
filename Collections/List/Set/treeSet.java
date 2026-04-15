package Collections.List.Set;

import java.util.TreeSet;

public class treeSet {
    public static void main(String[] args) {
        TreeSet<Integer>list=new TreeSet<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(10);

        System.out.println(list);
    }
}
