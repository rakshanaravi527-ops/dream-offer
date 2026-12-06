import java.util.*;

class Solution {
    public int totalNumbers(int[] digits) {
        int[] count = new int[10];
        for (int d : digits) {
            count[d]++;
        }

        Set<Integer> uniqueNumbers = new HashSet<>();
        backtrack(0, 0, count, uniqueNumbers);
        return uniqueNumbers.size();
    }

    private void backtrack(int pos, int current, int[] count, Set<Integer> uniqueNumbers) {
        if (pos == 3) {
            uniqueNumbers.add(current);
            return;
        }

        for (int d = 0; d <= 9; d++) {
            if (count[d] == 0) {
                continue;
            }
            if (pos == 0 && d == 0) {
                continue;
            }
            if (pos == 2 && d % 2 != 0) {
                continue;
            }

            count[d]--;
            backtrack(pos + 1, current * 10 + d, count, uniqueNumbers);
            count[d]++;
        }
    }
}