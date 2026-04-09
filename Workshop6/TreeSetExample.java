package Workshop6;

import java.util.*;

public class TreeSetExample {
    public static void main(String[] args) {

        TreeSet<String> names = new TreeSet<>();

        names.add("Ram");
        names.add("Sita");
        names.add("Hari");
        names.add("Ram"); 

        System.out.println(names);
    }
}
