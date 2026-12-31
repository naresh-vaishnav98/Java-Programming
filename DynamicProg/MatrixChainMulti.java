package DynamicProg;

public class MatrixChainMulti {


    public static int mcm(int arr[], int i, int j) {

        // Base Case
        if (i == j) {
            return 0;
        }

        int ans = Integer.MAX_VALUE;

        // Try every possible partition
        for (int k = i; k < j; k++) {

            int cost1 = mcm(arr, i, k);

            int cost2 = mcm(arr, k + 1, j);

            int cost3 = arr[i - 1] * arr[k] * arr[j];

            int totalCost = cost1 + cost2 + cost3;

            ans = Math.min(ans, totalCost);
        }

        return ans;
    }

    public static void main(String args[]){
        int arr[] = {10, 20, 30, 40};

        int n = arr.length;

        System.out.println(mcm(arr, 1, n - 1));
    }
}
