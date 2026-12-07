import java.util.*;

public class SortByFrequency {

    public static void sortByFreq(String str){
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < str.length(); i++){
            if (map.containsKey(str.charAt(i)) ) {
                int val = map.get(str.charAt(i));
                map.put(str.charAt(i), val+1);
            }else{
                map.put(str.charAt(i), 1);
            }
        }

        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(
                    b.getValue(), a.getValue()
                )
            );

        // Step 3: Add all entries
        pq.addAll(map.entrySet());

        // Step 4: Print decreasing frequency
        while (!pq.isEmpty()) {

            Map.Entry<Character, Integer> entry = pq.remove();

            for (int i = 0; i < entry.getValue(); i++) {
                System.out.print(entry.getKey());
            }
        }
    }
    public static void main(String args[]){
        sortByFreq("tree");
        // sortByFreq("cccaaa");
    }
}
