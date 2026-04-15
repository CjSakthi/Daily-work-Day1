package Collections.List.queue;

import java.util.PriorityQueue;

public class priorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer>list=new PriorityQueue<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);

        System.out.println(list);

        System.out.println(list.remove(3));
    }
}
