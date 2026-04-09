package Workshop6;

import java.util.*;

public class PrinterQueue {
    public static void main(String[] args) {

        ArrayDeque<String> queue = new ArrayDeque<>();

        queue.offer("Document1");
        queue.offer("Document2");
        queue.offer("Document3");

        queue.poll();

        queue.offer("Document4");
        queue.offer("Document5");

        System.out.println("Next Job: " + queue.peek());
        System.out.println("Queue: " + queue);
    }
}
