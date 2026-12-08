import java.util.*;

public class Insertion {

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

    public static boolean search(String word){
        Node curr = root;
        for(int i = 0; i < word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if (curr.childrens[idx] == null) {
                return false;
            }
            curr = curr.childrens[idx];
        }
        return curr.eow;
    }
    public static void main(String args[]){
        String words[] = {"apple", "app", "bat"};

        for(String word : words){
            insert(word);
        }
        System.out.println("All words inserted successfully!");

        System.out.println(search("apple")); // true
        System.out.println(search("app"));   // true
        System.out.println(search("appl"));  // false
        System.out.println(search("bat"));   // true
        System.out.println(search("ball"));  // false
    }
}
