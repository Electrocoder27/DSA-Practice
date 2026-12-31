class Solution {
    private int[] dp;

    private int solve(int mask, int n, int[] indegree, ArrayList<ArrayList<Integer>> adj, int[] score) {
        if (mask == (1 << n) - 1) {
            return 0;
        }

        if (dp[mask] != -1) {
            return dp[mask];
        }

        int pos = Integer.bitCount(mask) + 1;
        int best = 0;

        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0) { // if already visited
                continue;
            }

            if (indegree[i] != 0) {
                continue;
            }

            for (int ch : adj.get(i)) {
                indegree[ch]--;
            }

            best = Math.max(best, score[i] * pos + solve(mask | (1 << i), n, indegree, adj, score));

            for (int ch : adj.get(i)) {
                indegree[ch]++;
            }
        }

        return dp[mask] = best;
    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[n];
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            indegree[v]++;
        }

        dp = new int[1 << n];
        Arrays.fill(dp, -1);

        return solve(0, n, indegree, adj, score);
    }
}