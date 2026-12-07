import java.util.Arrays;

class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);

        int j = 0;
        int minRadius = 0;

        for (int house : houses) {
            // Move heater pointer right while the next heater is as close or closer
            while (j + 1 < heaters.length &&
                   Math.abs(heaters[j + 1] - house) <= Math.abs(heaters[j] - house)) {
                j++;
            }

            int nearestDistance = Math.abs(heaters[j] - house);
            minRadius = Math.max(minRadius, nearestDistance);
        }

        return minRadius;
    }
}