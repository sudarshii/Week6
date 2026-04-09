package Workshop6;
import java.util.*;

public class RotateArrayList {
    public static void main(String[] args) {

        ArrayList<Integer> list =
                new ArrayList<>(Arrays.asList(1,2,3,4,5));

        int rotate = 2;

        Collections.rotate(list, rotate);

        System.out.println("Rotated List: " + list);
    }
}
