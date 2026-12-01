import java.util.*;

public class NaerByCars {

    public static class cars{
        int x;
        int y;
        int distSq;
        int index;

        cars(int x, int y, int index){
            this.x = x;
            this.y = y;
            this.distSq = (x*x) + (y*y);
            this.index = index;
        }
    }

    public static void nearByCars(int points[][], int k){
        PriorityQueue<cars> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.distSq, a.distSq));

        for(int i = 0; i < points.length; i++){
            int x = points[i][0];
            int y = points[i][1];

            pq.add(new cars(x, y, i));

            if (pq.size() > k) {
                pq.remove();
            }
        }

        while (!pq.isEmpty()) {
            cars c = pq.remove();

            System.out.println("Car " + c.index + " -> (" + c.x + ", " + c.y + ")");
        }
    }
    public static void main(String args[]){

        int points[][] = {
            {3, 3},
            {5, -1},
            {-2, 4}
        };

        int K = 2;

        nearByCars(points, K);
    }
}
