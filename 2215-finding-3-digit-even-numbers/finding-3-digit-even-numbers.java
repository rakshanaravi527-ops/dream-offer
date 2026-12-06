import java.util.*;

class Solution {
    public int[] findEvenNumbers(int[] digits) {
        int[] freq = new int[10];
        for (int d : digits) {
            freq[d]++;
        }

        List<Integer> valid = new ArrayList<>();

        for (int num = 100; num <= 998; num += 2) {
            int hundreds = num / 100;
            int tens = (num / 10) % 10;
            int ones = num % 10;

            freq[hundreds]--;
            freq[tens]--;
            freq[ones]--;

            if (freq[hundreds] >= 0 && freq[tens] >= 0 && freq[ones] >= 0) {
                valid.add(num);
            }

            freq[hundreds]++;
            freq[tens]++;
            freq[ones]++;
        }

        int[] ans = new int[valid.size()];
        for (int i = 0; i < valid.size(); i++) {
            ans[i] = valid.get(i);
        }
        return ans;
    }
}