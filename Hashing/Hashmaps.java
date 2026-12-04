import java.util.*;

public class Hashmaps {
    public static void main(String args[]){
        // System.out.println("Hello");
        HashMap<String,Integer> map = new HashMap<>();

        map.put("India", 125);
        map.put("US", 100);
        map.put("Nepal", 50);
        map.put("Germany", 105);
        map.put("Russia", 165);
        
        System.out.println(map);
        
        System.out.println(map.keySet());
        // map.clear();
        System.out.println(map.get("US"));
        System.out.println(map.isEmpty());
        System.out.println(map.containsKey("Germany"));
        System.out.println(map.remove("Germany"));
        System.out.println(map.size());
    }
}
