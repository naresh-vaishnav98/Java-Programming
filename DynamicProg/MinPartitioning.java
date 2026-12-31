package DynamicProg;

public class MinPartitioning {

    public static int minPartition(int arr[]){

        int n = arr.length;

        int sum = 0;

        for(int i = 0; i < n; i++){
            sum += arr[i];
        }

        boolean dp[][] = new boolean[n+1][sum/2+1];

        // Initialization
        for(int i = 0; i <= n; i++){
            dp[i][0] = true;
        }

        // Tabulation
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= sum/2; j++){

                int v = arr[i-1];

                if(v <= j){
                    dp[i][j] = dp[i-1][j] ||
                               dp[i-1][j-v];
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        // Minimum difference
        int ans = Integer.MAX_VALUE;

        for(int j = sum/2; j >= 0; j--){
            if(dp[n][j]){
                ans = sum - 2*j;
                break;
            }
        }

        return ans;
    }

    public static void main(String args[]){

        int arr[] = {1, 6, 11, 5};

        System.out.println(minPartition(arr));
    }
}