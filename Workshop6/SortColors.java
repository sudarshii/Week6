package Workshop6;

import java.util.*;

public class SortColors {
    public static void main(String[] args) {

        ArrayList<String> colors =
                new ArrayList<>(Arrays.asList("Red","Blue","Green","Black"));

        Collections.sort(colors);
        System.out.println(colors);

        Collections.sort(colors, Collections.reverseOrder());
        System.out.println(colors);
    }
}
