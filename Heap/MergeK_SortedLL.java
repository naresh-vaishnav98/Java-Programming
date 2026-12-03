import java.util.*;

public class MergeK_SortedLL {

    public static class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static Node mergeLL(Node[] lists){
        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a.data, b.data)
        );

        for(Node head : lists){
            Node temp = head;
            while (temp != null) {
                pq.add(temp);
                temp = temp.next;
            }
        }

        Node dummy = new Node(-1);
        Node tail = dummy;

        while (!pq.isEmpty()) {
            tail.next = pq.remove();
            tail = tail.next;
        }
        tail.next = null;
        return dummy.next;
    }

    public static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
    public static void main(String args[]){
        // First Linked List
        Node head1 = new Node(1);
        head1.next = new Node(3);
        head1.next.next = new Node(7);

        // Second Linked List
        Node head2 = new Node(2);
        head2.next = new Node(4);
        head2.next.next = new Node(8);

        // Third Linked List
        Node head3 = new Node(9);
        head3.next = new Node(10);
        head3.next.next = new Node(11);

        // Store all linked list heads in an array
        Node[] lists = {head1, head2, head3};

        // Merge K sorted linked lists
        Node result = mergeLL(lists);

        // Print final sorted linked list
        printList(result);
    }
}
