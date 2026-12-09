import java.util.*;

public class UniqueSubstring {

    public static class Node{
        Node children[] = new Node[26];
        boolean eow = false;
    }

    static Node root = new Node();
    public static int insert(String word){
        Node curr = root;
        int count = 0;
        for(int i = 0; i < word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
                count++;
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
        return count;
    }

    public static int uniqueCount(String str){
        int totalCount = 0;
        for(int i = 0; i < str.length(); i++){
            String ans = "";
            for(int j = i; j < str.length(); j++){
                char ch = str.charAt(j);
                ans += ch;
                totalCount += insert(ans);
            }
        }
        return totalCount+1;
    }


    public static void main(String args[]){

        System.out.println(uniqueCount("ababa"));
    }
}
