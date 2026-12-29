import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            need[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int fullMask = totalMasks - 1;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            int curProfit = dp[mask];
            if (curProfit == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;
            int remaining = fullMask ^ mask;

            while (remaining != 0) {
                int lowestBit = remaining & -remaining;
                int v = Integer.numberOfTrailingZeros(lowestBit);
                remaining ^= lowestBit;

                if ((mask & need[v]) == need[v]) {
                    int nextMask = mask | lowestBit;
                    int nextProfit = curProfit + pos * score[v];
                    if (nextProfit > dp[nextMask]) {
                        dp[nextMask] = nextProfit;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}