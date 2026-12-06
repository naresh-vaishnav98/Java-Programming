import java.util.*;

public class largestSubArrayWith0Sum {

    public static int largestSubarray(int arr[]) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            // Case 1: Prefix sum itself is zero
            if (sum == 0) {
                maxLength = i + 1;
            }

            // Case 2: Prefix sum already exists
            if (map.containsKey(sum)) {

                int length = i - map.get(sum);

                maxLength = Math.max(maxLength, length);

            } else {

                // Store only first occurrence
                map.put(sum, i);
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, -2, 4, -4};

        System.out.println(largestSubarray(arr));
    }
}
