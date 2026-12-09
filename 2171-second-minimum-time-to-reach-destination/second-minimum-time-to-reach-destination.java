import java.util.*;

class Solution {
    public int secondMinimum(int n, int[][] edges, int time, int change) {
        List<Integer>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            graph[u].add(v);
            graph[v].add(u);
        }

        int[] dist1 = new int[n + 1];
        int[] dist2 = new int[n + 1];
        Arrays.fill(dist1, Integer.MAX_VALUE);
        Arrays.fill(dist2, Integer.MAX_VALUE);
        dist1[1] = 0;

        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{1, 0});

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int u = curr[0];
            int curTime = curr[1];

            int cycle = curTime / change;
            int departTime = (cycle % 2 == 0) ? curTime : (cycle + 1) * change;
            int nextTime = departTime + time;

            for (int v : graph[u]) {
                if (nextTime < dist1[v]) {
                    dist1[v] = nextTime;
                    queue.offer(new int[]{v, nextTime});
                } else if (nextTime > dist1[v] && nextTime < dist2[v]) {
                    if (v == n) {
                        return nextTime;
                    }
                    dist2[v] = nextTime;
                    queue.offer(new int[]{v, nextTime});
                }
            }
        }

        return -1;
    }
}