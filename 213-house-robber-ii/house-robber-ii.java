class Solution {
    public int rob(int[] money) {
        int n = money.length;
        if (n == 1) return money[0];
        int prev1 = money[1];
        int prev2 = 0;
        for (int i = 2; i < n; i++) {
            int curr = Math.max(money[i] + prev2, prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        int max1 = prev1;
        prev1 = money[0];
        prev2 = 0;
        for (int i = 1; i < n - 1; i++) {
            int curr = Math.max(money[i] + prev2, prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        return Math.max(max1, prev1);
    }
}