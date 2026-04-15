package Collections.List.map;

import java.util.HashMap;

public class hashmap {
    public static void main(String[] args) {
        HashMap<Integer,String>list=new HashMap<>();
        list.put(1," sakthi");
        list.put(1,"Ram");
        list.put(null,"kamal");
        list.put(3,null);
        list.put(4,null);


        list.put(2,"Ram");
        System.out.println(list);
    }
}
