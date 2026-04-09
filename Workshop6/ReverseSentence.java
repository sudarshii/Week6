package Workshop6;

import java.util.*;

public class ReverseSentence {
    public static void main(String[] args) {

        String sentence = "Hello World";
        Stack<String> stack = new Stack<>();

        for(String word : sentence.split(" "))
            stack.push(word);

        while(!stack.isEmpty())
            System.out.print(stack.pop() + " ");
    }
}