import java.util.*;

public class SubarraySumEqual2K {

    public static int sumEqual2K(int arr[], int k){
        // HashMap<Integer,Integer> hm = new HashMap<>();

        
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            int sum = 0;
            for(int j = i; j < arr.length; j++){
                sum += arr[i];
                if (sum == k) {
                    count++;
                }
            }
            
        }
        return count;
    }

    public static int subarraySum(int arr[], int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        // Prefix sum 0 initially occurs once
        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            // Calculate current prefix sum
            sum += arr[i];

            // Find required prefix sum
            int required = sum - k;

            // Check how many times required sum occurred
            if (map.containsKey(required)) {
                count += map.get(required);
            }

            // Store/update current prefix sum frequency
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
    public static void main(String args[]){
        int arr[] = {1,2,3};
        //Brute force(Without Hashmap)
        System.out.println(sumEqual2K(arr, 3));

        //Optimized (With hashmap)
        System.out.println(subarraySum(arr, 3));
    }
}
