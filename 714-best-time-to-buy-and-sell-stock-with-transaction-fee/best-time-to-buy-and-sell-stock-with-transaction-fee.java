class Solution {
    public int maxProfit(int[] arr, int fee) {
        int n = arr.length;
        int buy = arr[0] + fee;
        int profit = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] + fee < buy) {
                buy = arr[i] + fee;
            } else if (arr[i] > buy) {
                profit += arr[i] - buy;
                buy = arr[i];
            }
        }
        return profit;
    }
}