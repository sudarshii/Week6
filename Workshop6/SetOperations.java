package Workshop6;
import java.util.*;

public class SetOperations {

    static Set<String> performUnion(Set<String> a, Set<String> b){
        Set<String> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    static Set<String> performIntersection(Set<String> a, Set<String> b){
        Set<String> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }

    static Set<String> performDifference(Set<String> a, Set<String> b){
        Set<String> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }

    public static void main(String[] args) {

        HashSet<String> set1 =
                new HashSet<>(Arrays.asList("Dog","Cat","Elephant","Lion"));

        HashSet<String> set2 =
                new HashSet<>(Arrays.asList("Cat","Giraffe","Dog","Monkey"));

        System.out.println("Union: " + performUnion(set1,set2));
        System.out.println("Intersection: " + performIntersection(set1,set2));
        System.out.println("Difference: " + performDifference(set1,set2));
    }
}