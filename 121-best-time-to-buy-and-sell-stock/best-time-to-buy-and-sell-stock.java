class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int largest = prices[n - 1];
        int ans = 0;
        for (int i = n - 1; i >= 0; i--) {
            ans = Math.max(ans, largest - prices[i]);
            largest = Math.max(largest, prices[i]);
        }
        return ans;
    }
}