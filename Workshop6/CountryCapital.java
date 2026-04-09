package Workshop6;

import java.util.*;

public class CountryCapital {

    static void printMap(HashMap<String,String> map){
        for(Map.Entry<String,String> e : map.entrySet())
            System.out.println(e.getKey()+" -> "+e.getValue());
    }

    static String getCapital(HashMap<String,String> map,String country){
        return map.get(country);
    }

    static boolean containsCapital(HashMap<String,String> map,String capital){
        return map.containsValue(capital);
    }

    public static void main(String[] args) {

        HashMap<String,String> countryCapitals = new HashMap<>();

        countryCapitals.put("Nepal","Kathmandu");
        countryCapitals.put("India","New Delhi");
        countryCapitals.put("Japan","Tokyo");
        countryCapitals.put("France","Paris");
        countryCapitals.put("USA","Washington DC");

        printMap(countryCapitals);

        System.out.println(getCapital(countryCapitals,"Nepal"));
        System.out.println(containsCapital(countryCapitals,"Tokyo"));
    }
}
