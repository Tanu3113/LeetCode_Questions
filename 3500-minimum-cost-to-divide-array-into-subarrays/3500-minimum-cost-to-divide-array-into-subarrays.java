class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n];
        long[] prefixCost = new long[n + 1];
        long[] suffixCost = new long[n + 1];

        prefixNums[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefixNums[i] = prefixNums[i - 1] + nums[i];
        }

        for (int i = 0; i < n; i++) {
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        for (int i = n - 1; i >= 0; i--) {
            suffixCost[i] = suffixCost[i + 1] + cost[i];
        }

        long[] dp = new long[n + 1];

        for (int r = 0; r < n; r++) {
            dp[r + 1] = Long.MAX_VALUE;

            for (int l = 0; l <= r; l++) {

                long segmentCost = prefixCost[r + 1] - prefixCost[l];

                long current = dp[l]
                        + prefixNums[r] * segmentCost;

                if (l > 0) {
                    current += (long) k * suffixCost[l];
                }

                dp[r + 1] = Math.min(dp[r + 1], current);
            }
        }

        return dp[n] + (long) k * prefixCost[n];
    }
}
