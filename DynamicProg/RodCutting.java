package DynamicProg;

public class RodCutting {
    public static int rodCuttingUnbounded(int price[], int len[], int rodLen) {

        int n = price.length;

        // DP Table
        int dp[][] = new int[n + 1][rodLen + 1];

        // Fill DP Table
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= rodLen; j++) {

                if (len[i - 1] <= j) {

                    // Include: Same row use hogi
                    int include = price[i - 1]
                                + dp[i][j - len[i - 1]];

                    // Exclude: Previous row use hogi
                    int exclude = dp[i - 1][j];

                    dp[i][j] = Math.max(include, exclude);

                } else {

                    // Cannot include
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][rodLen];
    }

    public static void main(String args[]){
        int price[] = {1, 5, 8, 9, 10, 17, 17, 20};
        int len[] = {1, 2, 3, 4, 5, 6, 7, 8};
        int rodLen = 8;

        System.out.println(rodCuttingUnbounded(price, len, rodLen));
    }
}
