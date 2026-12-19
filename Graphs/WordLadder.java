import java.util.*;
import java.util.LinkedList;

public class WordLadder {

    static class Pair {
        String word;
        int length;

        Pair(String word, int length) {
            this.word = word;
            this.length = length;
        }
    }

    public static int wordLadr(HashSet<String> hs, String start, String target){
        Queue<Pair> q = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();

        q.add(new Pair(start, 1) );
        visited.add(start);
        
        while (!q.isEmpty()) {
            Pair curr = q.remove();

            String currWord = curr.word;
            int currLength = curr.length;
            char[] chars = currWord.toCharArray();

            for(int i = 0; i < chars.length; i++){

                char original = chars[i];

                for(char ch = 'A'; ch <= 'Z'; ch++){

                    chars[i] = ch;

                    String newWord = new String(chars);

                    // Dictionary aur visited check yahan karenge
                    if (hs.contains(newWord) && !visited.contains(newWord)) {
                        if (newWord.equals(target)) {
                            return currLength + 1;
                        }else{
                            q.add(new Pair(newWord, currLength + 1));
                            visited.add(newWord);
                        }
                    }
                }

                chars[i] = original;
            }
        }
        
        return -1;
    }
    public static void main(String args[]){
        HashSet<String> hs = new HashSet<>();
        hs.add("POON");
        hs.add("PLEE");
        hs.add("SAME");
        hs.add("POIE");
        hs.add("PLEA");
        hs.add("PLIE");
        hs.add("POIN");
        
        System.out.println(wordLadr(hs, "TOON", "PLEE"));
    }
}
