import java.util.*;
import java.util.LinkedList;

public class BottomViewOfBT {

    public static class Node{
        int data;
        Node left, right;

        Node(int data){
            this.data = data;
        }
    }
    
    public static class Info{
        Node node;
        int hd;
        Info(Node node, int hd){
            this.node = node;
            this.hd = hd;
        }
    }

    public static void bottomView(Node root){
        if (root == null) {
            return ;
        }

        Queue<Info> q = new LinkedList<>();
        HashMap<Integer, Integer> hm = new HashMap<>();

        q.add(new Info(root, 0));

        while (!q.isEmpty()) {
            Info currInfo = q.remove();

            Node node = currInfo.node;
            int hd = currInfo.hd;

            hm.put(hd, node.data);

            if (node.left != null) {
                q.add(new Info(node.left, hd-1));
            }
            if (node.right != null) {
                q.add(new Info(node.right, hd+1));
            }
        }

        for (int value : hm.values()) {
            System.out.println(value);
        }

    }
    public static void main(String args[]){
        Node root = new Node(20);
        root.left = new Node(8);
        root.left.left = new Node(5);
        root.left.right = new Node(3);
        root.left.right.left = new Node(10);
        root.left.right.right = new Node(14);
        root.right = new Node(22);
        root.right.right = new Node(25);

        bottomView(root);
    }
}
