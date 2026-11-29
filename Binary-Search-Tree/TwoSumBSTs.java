import java.util.*;
public class TwoSumBSTs {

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

    public static boolean TwoSumBSt(Node root, Node newRoot, int target){
        if(root == null || newRoot == null){
            return false;
        }

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        
        list1 = inOrder(root, list1);
        list2 = inOrder(newRoot, list2);

        int i = 0;
        int j = list2.size()-1;

        while (i < list1.size() && j >= 0) {
            int sum = list1.get(i) + list2.get(j);
            if (sum == target) {
                return true;
            }else if (sum < target) {
                i++;
            }else{
                j--;
            }
        }
        return false;
    }
    public static void main(String args[]){
        Node root = new Node(8);
        root.left = new Node(5);
        root.left.left = new Node(2);
        root.left.right = new Node(6);
        root.right = new Node(11);
        root.right.left = new Node(10);
        root.right.right = new Node(13);

        Node newRoot = new Node(10);
        newRoot.left = new Node(6);
        newRoot.left.left = new Node(3);
        newRoot.left.right = new Node(8);
        newRoot.right = new Node(15);
        newRoot.right.left = new Node(12);
        newRoot.right.right = new Node(18);

        System.out.println(TwoSumBSt(root, newRoot, 18));
    }
}
