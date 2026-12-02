import java.util.*;

public class WeakestSoldiers {

    public static class Row{
        int soldiers;
        int index;

        Row(int soldiers, int index){
            this.soldiers = soldiers;
            this.index = index;
        }
    }

    public static int[] weakestSoldier(int army[][], int k){
        PriorityQueue<Row> pq = new PriorityQueue<>((a,b) -> {
            if (a.soldiers == b.soldiers) {
                    return a.index - b.index;
            }
            return a.soldiers - b.soldiers;
        });

        for(int i = 0; i < army.length; i++){
            int count = 0;
            for(int j = 0; j < army[i].length; j++){
                if (army[i][j] == 1) {
                    count++;
                }
            }
            pq.add(new Row(count, i));
        }

        int arr[] = new int[k];
        for(int i = 0; i < k; i++){
            arr[i] = pq.remove().index;
        }

        return arr;
    }
    public static void main(String args[]){
        int army[][] = {{1, 0, 0, 0},
            {1, 1, 1, 1},
            {1, 0, 0, 0},
            {1, 1, 0, 0},
            {1, 1, 1, 0}};

        System.out.println(
            Arrays.toString(weakestSoldier(army, 3))
        );
    }
}
