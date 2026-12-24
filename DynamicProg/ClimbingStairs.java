package DynamicProg;

public class ClimbingStairs {

    public static int climbStrReccusion(int n){
        if (n == 0 || n == 1) {
            return 1;
        }

        return climbStrReccusion(n-1) + climbStrReccusion(n-2);
    }

    public static int climbStrMemoization(int n,  int dp[]){
        if (n == 0 || n == 1) {
            return 1;
        }
        if (dp[n] != 0) {
            return dp[n];
        }

        dp[n] = climbStrMemoization(n-1, dp) + climbStrMemoization(n-2, dp);
        return dp[n];
    }

    public static int climbStrVariation(int n){
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }

        return climbStrVariation(n-1) + climbStrVariation(n-2) + climbStrVariation(n-3);
    }

    public static int climbStrTabulation(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        int dp[] = new int[n + 1];

        // Base Cases
        dp[0] = 1;
        dp[1] = 1;

        // Bottom-up calculation
        for (int i = 2; i <= n; i++) {

            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }
    public static void main(String args[]){
        int n = 4;
        int dp[] = new int[n+1];
        System.out.println(climbStrReccusion(n));
        System.out.println(climbStrMemoization(n, dp));
        System.out.println(climbStrVariation(n));
        System.out.println(climbStrTabulation(n));
    }
}
