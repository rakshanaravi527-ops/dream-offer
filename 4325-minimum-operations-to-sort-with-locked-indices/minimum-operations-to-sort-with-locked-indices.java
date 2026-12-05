class Solution {
    public int minOperations(int[] nums, int[] locked, int k) {
        int n = nums.length;
        int unlockNeeded = 0;
        int prefixMax = 0;

        for (int i = 0; i < n; i++) {
            prefixMax = Math.max(prefixMax, nums[i]);
            if (locked[i] == 1) {
                boolean canStayLocked = (nums[i] == i + 1) && (prefixMax == i + 1);
                if (!canStayLocked) {
                    unlockNeeded++;
                }
            }
        }

        if (unlockNeeded > k) {
            return -1;
        }

        long inversions = countInversions(nums, new int[n], 0, n - 1);
        return (int) (inversions + unlockNeeded);
    }

    private long countInversions(int[] arr, int[] temp, int left, int right) {
        if (left >= right) {
            return 0L;
        }
        int mid = left + (right - left) / 2;
        long count = countInversions(arr, temp, left, mid)
                   + countInversions(arr, temp, mid + 1, right);

        int i = left;
        int j = mid + 1;
        int idx = left;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[idx++] = arr[i++];
            } else {
                temp[idx++] = arr[j++];
                count += (mid - i + 1);
            }
        }

        while (i <= mid) {
            temp[idx++] = arr[i++];
        }
        while (j <= right) {
            temp[idx++] = arr[j++];
        }

        System.arraycopy(temp, left, arr, left, right - left + 1);
        return count;
    }
}