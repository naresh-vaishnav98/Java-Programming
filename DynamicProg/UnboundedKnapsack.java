package DynamicProg;

public class UnboundedKnapsack {


    public static int unboundedKnapsack(int val[], int wt[], int W) {

        int n = val.length;

        // DP Table
        int dp[][] = new int[n + 1][W + 1];

        // Fill DP Table
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= W; j++) {

                if (wt[i - 1] <= j) {

                    // Include: Same row use hogi
                    int include = val[i - 1]
                                + dp[i][j - wt[i - 1]];

                    // Exclude: Previous row use hogi
                    int exclude = dp[i - 1][j];

                    dp[i][j] = Math.max(include, exclude);

                } else {

                    // Cannot include
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][W];
    }

    public static void main(String args[]){
        int val[] = {15, 20, 30};
        int wt[] = {2, 3, 4};
        int W = 7;

        System.out.println(unboundedKnapsack(val, wt, W));
    }
}
