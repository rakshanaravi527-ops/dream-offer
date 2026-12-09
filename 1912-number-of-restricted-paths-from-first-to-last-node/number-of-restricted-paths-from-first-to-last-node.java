import java.util.*;

class Solution {
    private static final int MOD = 1_000_000_007;

    public int countRestrictedPaths(int n, int[][] edges) {
        List<int[]>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            graph[u].add(new int[]{v, w});
            graph[v].add(new int[]{u, w});
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[n] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );
        pq.offer(new long[]{n, 0});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            int u = (int) curr[0];
            long d = curr[1];

            if (d > dist[u]) {
                continue;
            }

            for (int[] next : graph[u]) {
                int v = next[0];
                long w = next[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{v, dist[v]});
                }
            }
        }

        Integer[] dp = new Integer[n + 1];
        return dfs(1, n, graph, dist, dp);
    }

    private int dfs(int u, int n, List<int[]>[] graph, long[] dist, Integer[] dp) {
        if (u == n) {
            return 1;
        }
        if (dp[u] != null) {
            return dp[u];
        }

        long ways = 0;
        for (int[] next : graph[u]) {
            int v = next[0];
            if (dist[u] > dist[v]) {
                ways = (ways + dfs(v, n, graph, dist, dp)) % MOD;
            }
        }

        dp[u] = (int) ways;
        return dp[u];
    }
}