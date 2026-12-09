import java.util.*;

class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<double[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double p = succProb[i];
            graph[u].add(new double[]{v, p});
            graph[v].add(new double[]{u, p});
        }

        double[] maxProb = new double[n];
        maxProb[start_node] = 1.0;

        // Max-heap ordered by current probability descending
        PriorityQueue<double[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b[1], a[1])
        );
        pq.offer(new double[]{start_node, 1.0});

        while (!pq.isEmpty()) {
            double[] curr = pq.poll();
            int u = (int) curr[0];
            double p = curr[1];

            if (u == end_node) {
                return p;
            }

            if (p < maxProb[u]) {
                continue;
            }

            for (double[] next : graph[u]) {
                int v = (int) next[0];
                double edgeProb = next[1];
                double nextProb = p * edgeProb;

                if (nextProb > maxProb[v]) {
                    maxProb[v] = nextProb;
                    pq.offer(new double[]{v, nextProb});
                }
            }
        }

        return 0.0;
    }
}