class Solution {
    public int digSum(int num) {
        int sum = 0;
        while (num != 0) {
            int dig = num % 10;
            sum += dig;
            num = num / 10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        int j = d;
        long ans = 0;
        Map<Integer, Integer> map = new HashMap<>();
        while (j < n) {
            int i = j - d;
            map.merge(digSum(nums[i]), 1, Integer::sum);
            ans += map.getOrDefault(digSum(nums[j]), 0);
            j++;
        }
        return ans;
    }
}