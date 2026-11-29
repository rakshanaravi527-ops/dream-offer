
import java.util.*;

class Solution {

    HashMap<Integer, Integer> map;
    int bound;
    Random random;

    public Solution(int n, int[] blacklist) {

        map = new HashMap<>();
        random = new Random();

        // Number of allowed integers
        bound = n - blacklist.length;

        // Store all blacklisted numbers
        Set<Integer> set = new HashSet<>();

        for (int num : blacklist) {
            set.add(num);
        }

        int last = n - 1;

        // Map blacklisted numbers in the allowed range
        for (int num : blacklist) {

            if (num < bound) {

                // Find a valid number from the upper range
                while (set.contains(last)) {
                    last--;
                }

                map.put(num, last);
                last--;
            }
        }
    }

    public int pick() {

        // Generate random number from [0, bound - 1]
        int num = random.nextInt(bound);

        // Return mapped value if blacklisted
        return map.getOrDefault(num, num);
    }
}
