import java.util.*;

public class KthSmallElement {
    public static class Node{
        int data;
        Node left = null;
        Node right = null;
        Node(int data){
            this.data = data;
        }
    }

    public static ArrayList<Integer> inOrder(Node root, ArrayList<Integer> list){
        if (root == null) {
            return null;
        }

        inOrder(root.left,list);
        list.add(root.data);
        inOrder(root.right, list);
        
        return list; 

    }

    public static int kthSmallElement(Node root, int k){
        if (root == null) {
            return -1;
        }
        ArrayList<Integer> list = new ArrayList<>();
        
        list = inOrder(root, list);

        return list.get(k-1);
    }
    public static void main(String args[]){
        Node root = new Node(8);
        root.left = new Node(5);
        root.left.left = new Node(2);
        root.left.right = new Node(6);
        root.right = new Node(11);
        root.right.left = new Node(10);
        root.right.right = new Node(13);

        // ArrayList<Integer> list = new ArrayList<>();
        System.out.println("Kth Small Element : "+kthSmallElement(root,3));
    }
}
