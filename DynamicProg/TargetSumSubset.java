package DynamicProg;

public class TargetSumSubset {


    public static boolean targetSumSubset(int arr[], int target) {

        int n = arr.length;

        // DP Table
        boolean dp[][] = new boolean[n + 1][target + 1];

        // Base Case 1: Sum 0 is always possible
        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        // Base Case 2: Zero elements cannot make positive sum
        for (int j = 1; j <= target; j++) {
            dp[0][j] = false;
        }

        // Fill DP Table
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= target; j++) {

                int v = arr[i - 1];

                if (v <= j) {

                    // Include
                    boolean ans1 = dp[i - 1][j - v];

                    // Exclude
                    boolean ans2 = dp[i - 1][j];

                    dp[i][j] = ans1 || ans2;

                } else {

                    // Cannot include
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][target];
    }

    public static void main(String args[]){
        // System.out.println("Hello");
        int arr[] = {4, 2, 7, 1, 3};
        int target = 10;

        System.out.println(targetSumSubset(arr, target));
    }
}
