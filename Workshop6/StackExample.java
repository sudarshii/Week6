package Workshop6;

import java.util.*;

public class StackExample {
    public static void main(String[] args) {

        Stack<String> tasks = new Stack<>();

        tasks.push("Read");
        tasks.push("Write");
        tasks.push("Code");

        tasks.pop();

        tasks.push("Debug");
        tasks.push("Test");

        System.out.println("Top Task: " + tasks.peek());
        System.out.println("Stack: " + tasks);
    }
}
