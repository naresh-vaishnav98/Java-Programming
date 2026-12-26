package DynamicProg;

public class KnapSack {
    public static int knapSackReccursion(int val[], int wt[], int W, int n){
        if (W == 0 || n == 0) {
            return 0;
        }

        if (wt[n-1] <= W) {
            //include
            int ans1 = val[n-1] + knapSackReccursion(val, wt, W-wt[n-1], n-1);

            //exclude
            int ans2 = knapSackReccursion(val, wt, W, n-1);

            return Math.max(ans1, ans2);
        }else{
            return knapSackReccursion(val, wt, W, n-1);
        }
    }

    public static int knapSackMemoization(int val[], int wt[], int W, int n, int dp[][]){
        if (W == 0 || n == 0) {
            return 0;
        }
        if (dp[n][W] != -1) {
            return dp[n][W];
        }

        if (wt[n-1] <= W) {
            //include
            int ans1 = val[n-1] + knapSackMemoization(val, wt, W-wt[n-1], n-1, dp);

            //exclude
            int ans2 = knapSackMemoization(val, wt, W, n-1, dp);

            dp[n][W] = Math.max(ans1, ans2);
            return dp[n][W];
        }else{
            dp[n][W] = knapSackMemoization(val, wt, W, n-1, dp);
            return dp[n][W];
        }
    }

    public static int knapSackTabulation(int val[], int wt[], int W) {

        int n = val.length;

        // DP Table
        int dp[][] = new int[n + 1][W + 1];

        // First row and first column are already 0

        // Fill DP Table
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= W; j++) {

                if (wt[i - 1] <= j) {

                    // Include
                    int ans1 = val[i - 1] + dp[i - 1][j - wt[i - 1]];

                    // Exclude
                    int ans2 = dp[i - 1][j];

                    dp[i][j] = Math.max(ans1, ans2);

                } else {

                    // Cannot include
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][W];
    }
    public static void main(String args[]){
        int val[] = {15, 14, 10, 45, 30};
        int wt[] = {2, 5, 1, 3, 4};
        int W = 7;

        int dp[][] = new int[val.length+1][W+1];
        for(int i = 0; i < val.length+1; i++){
            for(int j = 0; j < W+1; j++){
                dp[i][j] = -1;
            }
        }

        System.out.println(knapSackReccursion(val, wt, W, val.length));

        System.out.println(knapSackMemoization(val, wt, W, val.length,dp));

        System.out.println(knapSackTabulation(val, wt, W));
    }

}
