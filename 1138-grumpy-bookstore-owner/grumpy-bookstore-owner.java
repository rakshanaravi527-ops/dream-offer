class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int n = customers.length;
        int baseSatisfied = 0;

        for (int i = 0; i < n; i++) {
            if (grumpy[i] == 0) {
                baseSatisfied += customers[i];
            }
        }

        int windowExtra = 0;
        int maxExtra = 0;

        for (int i = 0; i < n; i++) {
            if (grumpy[i] == 1) {
                windowExtra += customers[i];
            }

            if (i >= minutes && grumpy[i - minutes] == 1) {
                windowExtra -= customers[i - minutes];
            }

            if (i >= minutes - 1 && windowExtra > maxExtra) {
                maxExtra = windowExtra;
            }
        }

        return baseSatisfied + maxExtra;
    }
}