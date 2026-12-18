class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;
            for (int j = 0; j < i; j++) {
                long subCost = prefNum[i] * (prefCost[i] - prefCost[j]);
                long penalty = k * (totalCost - prefCost[j]);
                dp[i] = Math.min(dp[i], dp[j] + subCost + penalty);
            }
        }

        return dp[n];
    }
}