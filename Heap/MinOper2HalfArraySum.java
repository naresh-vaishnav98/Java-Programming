import java.util.*;

public class MinOper2HalfArraySum {

    public static int minOperation(int arr[]){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        int arrTot = 0;
        for(int i = 0; i < arr.length; i++){
            pq.add(arr[i]);
            arrTot += arr[i];
        }

        int arrHalf = arrTot/2;

        int operations = 0;

        while (arrTot > arrHalf) {
            int currMax = pq.remove();
            int currHalf = currMax/2;

            arrTot -= currHalf;
            pq.add(currHalf);

            operations++;
        }

        return operations;
    }
    public static void main(String args[]){
        int arr[] = {1, 5, 8, 19};
        System.out.println(minOperation(arr));
    }
}
