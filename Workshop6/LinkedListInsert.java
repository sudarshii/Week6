package Workshop6;

import java.util.*;

public class LinkedListInsert {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        System.out.println("Is empty? " + list.isEmpty());

        list.addFirst(10);
        list.addLast(20);
        list.addFirst(5);
        list.addLast(30);

        System.out.println("LinkedList: " + list);
    }
}
