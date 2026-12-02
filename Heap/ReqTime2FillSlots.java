import java.util.*;

public class ReqTime2FillSlots {

    public static int minTime2FillSlots(int arr[], int N){
        Queue<Integer> q = new LinkedList<>();
        boolean visited[] = new boolean[N + 1];

        for(int slot : arr){
            if (!visited[slot]) {
                q.add(slot);
                visited[slot] = true;
            }
        }

        int time = 0;
        while (!q.isEmpty()) {
            int size = q.size();

            for(int i = 0; i < size; i++){
                int curr = q.remove();

                if (curr - 1 >= 1 && !visited[curr -1]) {
                    visited[curr-1] = true;
                    q.add(curr-1);
                }

                if (curr + 1 <= N && !visited[curr + 1]) {
                    visited[curr + 1] = true;
                    q.add(curr + 1);
                }
            }
            if (!q.isEmpty()) {
                time++;
            }
        }
        return time;
    }
    public static void main(String args[]){
        int arr[] = {1, 2, 5};
        System.out.println(minTime2FillSlots(arr, 5));
    }
}
