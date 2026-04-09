package Workshop6;

import java.util.*;

public class LinkedListColors {
    public static void main(String[] args) {

        LinkedList<String> colors = new LinkedList<>();

        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Black");

        // Iterate
        for(String c : colors)
            System.out.println(c);

        // Check existence
        System.out.println("Contains Red? " + colors.contains("Red"));

        // Shuffle
        Collections.shuffle(colors);
        System.out.println("Shuffled: " + colors);

        // Sort ascending
        Collections.sort(colors);
        System.out.println("Sorted: " + colors);
    }
}
