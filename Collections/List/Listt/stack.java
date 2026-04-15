package Collections.List.Listt;

import java.util.Stack;

public class stack {
    public static void main(String[] args) {
        Stack<Integer>list=new Stack<>();

        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);

        System.out.println(list);
        System.out.println(list.pop());
        list.push(20);
        System.out.println(list);
    }
}
