class Solution {
    public int maxProfit(int[] arr, int fee) {
        int n = arr.length;
          int buyNext = 0;
       int sellNext = arr[n - 1] - fee;
        for (int i = n - 2; i >= 0; i--) {
            int buyCurr = Math.max(-arr[i] + sellNext, buyNext);
            int sellCurr = Math.max((arr[i] - fee) + buyNext, sellNext);
            sellNext = sellCurr;
            buyNext = buyCurr;
        } 
        return buyNext;
    }
}