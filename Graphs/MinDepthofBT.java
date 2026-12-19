import java.util.*;
import java.util.LinkedList;

public class MinDepthofBT {

    public static class Node{
        int data;
        Node left, right = null;

        public Node(int data){
            this.data = data;
        }
    }

    public static int minDepth(Node root){
        if (root == null) {
            return -1;
        }
        Queue<Node> q = new LinkedList<>();

        q.add(root);
        int depth = 1;

        while (!q.isEmpty()){
            int size = q.size();
            for(int i = 0; i < size; i++){
                Node curr = q.remove();
                if (curr.left == null && curr.right == null) {
                    return depth;
                }
                if (curr.left != null) {
                    q.add(curr.left);
                }
                if (curr.right != null) {
                    q.add(curr.right);
                }
            }
            depth++;
        }
        return depth;
    }


    public static void main(String args[]){
        // Tree
        Node root = new Node(1);
        
        root.left = new Node(8);
        root.right = new Node(2);
        
        root.left.left = new Node(6);
        root.left.right = new Node(5);
        root.right.left = new Node(9);

        System.out.println(minDepth(root));

    }
}
