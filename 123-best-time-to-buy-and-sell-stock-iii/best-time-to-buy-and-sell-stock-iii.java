class Solution {
    public int maxProfit(int[] arr) {
        int n = arr.length;
        int[][] dp = new int[2][3];
        dp[0][0] = dp[0][1] = dp[0][2] = arr[n - 1];
        dp[1][0] = dp[1][1] = dp[1][2] = 0;
        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j <= 2; j++) {
                int buy = 0;
                if (j != 2) {
                    buy = Math.max(-arr[i] + dp[0][j + 1], dp[1][j]);
                }
                int notBuy = Math.max(arr[i] + dp[1][j], dp[0][j]);
                dp[1][j] = buy;
                dp[0][j] = notBuy;
            }
        }
        return dp[1][0];
    }
}