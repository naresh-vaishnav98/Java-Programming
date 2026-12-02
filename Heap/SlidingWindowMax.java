import java.util.*;

public class SlidingWindowMax {

    public static int[] maxSlidingWindow(int arr[], int k){
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(b[0], a[0])
        );

        int ans[] = new int[arr.length - k + 1];

        for(int i = 0; i < arr.length; i++){
            pq.add(new int[]{arr[i],i});

            while (!pq.isEmpty() && pq.peek()[1] <= i - k) {
                pq.remove();
            }

            if (i >= k - 1) {
                ans[i - k + 1] = pq.peek()[0];
            }
        }
        return ans;
    }
    public static void main(String args[]){
        int arr[] = {1, 3, -1, -3, 5, 3, 6, 7};

        int k = 3;

        System.out.println(
            Arrays.toString(maxSlidingWindow(arr, k))
        );
    }
}
