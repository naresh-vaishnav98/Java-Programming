import java.util.*;

public class WordBreakProblem {
    public static class Node{
        Node childrens[] = new Node[26];
        boolean eow = false;
    }

    static Node root = new Node();

    public static void insert(String word){
        Node currNode = root;

        for(int level = 0; level < word.length(); level++){
            int idx = word.charAt(level) - 'a';
            if (currNode.childrens[idx] == null) {
                currNode.childrens[idx] = new Node();
            }
            currNode = currNode.childrens[idx];
        }
        currNode.eow = true;
    }

    public static boolean wordBreak(String str, int start){
        if (start == str.length()) {
            return true;
        }

        Node curr = root;

        for(int i = start; i < str.length(); i++){
            int idx = str.charAt(i) - 'a';
            if (curr.childrens[idx] == null) {
                return false;
            }
            curr = curr.childrens[idx];
            if (curr.eow == true) {
                if (wordBreak(str, i+1)) {
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String args[]){

        String dictionary[] = {"i", "like", "sam", "sung", "samsung"};

        String str = "ilikesamsung";

        for (String word : dictionary) {
            insert(word);
        }

        System.out.println(wordBreak(str, 0));
    }
}
