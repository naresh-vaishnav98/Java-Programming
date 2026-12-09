import java.util.*;

public class LongestWordWithPrefix {
    public static class Node{
        Node children[] = new Node[26];
        boolean eow = false;
    }
    static Node root = new Node();
    static String ans = "";

    public static void insert(String word){
        Node curr = root;
        for(int i = 0; i < word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static void longestPrefix(Node curr, StringBuilder temp){
        if (curr.eow) {
            String currWord = temp.toString();
            if (currWord.length() > ans.length() || (currWord.length() == ans.length() && currWord.compareTo(ans) < 0)) {
                ans = currWord;
            }
        }

        for(int i = 0; i < 26; i++){
            if (curr.children[i] != null && curr.children[i].eow == true) {
                temp.append((char)(i + 'a'));
                longestPrefix(curr.children[i], temp);
                temp.deleteCharAt(temp.length() - 1);
            }
        }
    }
    public static void main(String args[]){
        String words[] = {
            "a", "banana", "app", "ap",
            "appl", "apply", "apple"
        };

        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }

        longestPrefix(root, new StringBuilder());

        System.out.println(ans);
    }    
}
