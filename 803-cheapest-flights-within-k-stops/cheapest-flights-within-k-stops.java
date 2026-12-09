class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int INF = Integer.MAX_VALUE / 2;
        int[] cost = new int[n];
        java.util.Arrays.fill(cost, INF);
        cost[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] temp = cost.clone();
            for (int[] flight : flights) {
                int u = flight[0];
                int v = flight[1];
                int price = flight[2];

                if (cost[u] != INF && cost[u] + price < temp[v]) {
                    temp[v] = cost[u] + price;
                }
            }
            cost = temp;
        }

        return cost[dst] == INF ? -1 : cost[dst];
    }
}