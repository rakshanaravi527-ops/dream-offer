
import java.util.*;

class Solution {
    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries) {

        boolean[][] reachable =
            new boolean[numCourses][numCourses];

        // Mark direct prerequisites
        for (int[] p : prerequisites) {
            reachable[p[0]][p[1]] = true;
        }

        // Floyd-Warshall algorithm
        for (int k = 0; k < numCourses; k++) {

            for (int i = 0; i < numCourses; i++) {

                for (int j = 0; j < numCourses; j++) {

                    if (reachable[i][k] && reachable[k][j]) {
                        reachable[i][j] = true;
                    }
                }
            }
        }

        // Answer queries
        List<Boolean> result = new ArrayList<>();

        for (int[] query : queries) {

            int u = query[0];
            int v = query[1];

            result.add(reachable[u][v]);
        }

        return result;
    }
}
