class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int total = 1 << n;
        long[] dp = new long[total];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == -1) continue;

            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {
                int bit = 1 << node;

                if ((mask & bit) != 0) continue;

                if ((mask & prereq[node]) == prereq[node]) {
                    int newMask = mask | bit;
                    long profit = dp[mask] + (long) score[node] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}