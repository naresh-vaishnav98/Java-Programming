import java.util.*;

public class N_Ropes {

    public static int nRopes(int ropes[]){
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int rope : ropes){
            pq.add(rope);
        }
        int totalCost = 0;

        while (pq.size() > 1) {
            int first = pq.remove();
            int second = pq.remove();

            int cost = first + second;
            totalCost += cost;

            pq.add(cost);
        }
        return totalCost;
    }
    public static void main(String args[]){
        int ropes[] = {4, 3, 2, 6};

        System.out.println(nRopes(ropes));
    }
}
