package Workshop6;

import java.util.*;

public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();
        students.add("Ram");
        students.add("Sita");
        students.add("Hari");
        students.remove("Hari");
        System.out.println("Students: " + students);
        ArrayList<String> examinees = new ArrayList<>();

        examinees.add("A");
        examinees.add("B");
        examinees.add("C");
        examinees.add("D");
        examinees.add("E");
        examinees.remove("C");

        System.out.println("Updated Examinees: " + examinees);
    }
}
