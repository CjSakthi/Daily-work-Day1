package Collections.List.Set;

import java.util.LinkedHashSet;

public class linkedHashSet {
    public static void main(String[] args) {
        LinkedHashSet<Integer>list=new LinkedHashSet<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(10);// dupl

        System.out.println(list);
    }
}
