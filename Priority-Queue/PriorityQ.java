import java.util.*;

public class PriorityQ {
    public static void main(String args[]){
        // System.out.println("hello");
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(5);
        pq.add(2);
        pq.add(4);
        pq.add(3);
        pq.add(1);

        while (!pq.isEmpty()) {
            System.out.println(pq.peek());
            pq.remove();
        }
    }
}
