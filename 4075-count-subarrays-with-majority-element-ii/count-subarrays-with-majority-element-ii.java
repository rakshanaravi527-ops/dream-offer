class Solution {
    public long countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + (nums[i] == target ? 1L : -1L);
        }
        return mergeSortAndCount(prefix, new long[n + 1], 0, n);
    }

    private long mergeSortAndCount(long[] arr, long[] temp, int left, int right) {
        if (left >= right) {
            return 0L;
        }
        int mid = left + (right - left) / 2;
        long count = mergeSortAndCount(arr, temp, left, mid)
                   + mergeSortAndCount(arr, temp, mid + 1, right);

        int i = left;
        for (int j = mid + 1; j <= right; j++) {
            while (i <= mid && arr[i] < arr[j]) {
                i++;
            }
            count += (i - left);
        }

        int p1 = left;
        int p2 = mid + 1;
        int idx = left;
        while (p1 <= mid && p2 <= right) {
            if (arr[p1] <= arr[p2]) {
                temp[idx++] = arr[p1++];
            } else {
                temp[idx++] = arr[p2++];
            }
        }
        while (p1 <= mid) {
            temp[idx++] = arr[p1++];
        }
        while (p2 <= right) {
            temp[idx++] = arr[p2++];
        }
        System.arraycopy(temp, left, arr, left, right - left + 1);

        return count;
    }
}