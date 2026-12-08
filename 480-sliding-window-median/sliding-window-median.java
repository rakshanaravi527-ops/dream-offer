import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    private PriorityQueue<Integer> small;
    private PriorityQueue<Integer> large;
    private Map<Integer, Integer> delayed;
    private int k;
    private int smallSize;
    private int largeSize;

    public double[] medianSlidingWindow(int[] nums, int k) {
        this.k = k;
        this.small = new PriorityQueue<>(Collections.reverseOrder());
        this.large = new PriorityQueue<>();
        this.delayed = new HashMap<>();
        this.smallSize = 0;
        this.largeSize = 0;

        for (int i = 0; i < k; i++) {
            insert(nums[i]);
        }

        double[] ans = new double[nums.length - k + 1];
        ans[0] = getMedian();

        for (int i = k; i < nums.length; i++) {
            insert(nums[i]);
            erase(nums[i - k]);
            ans[i - k + 1] = getMedian();
        }

        return ans;
    }

    private void insert(int num) {
        if (small.isEmpty() || num <= small.peek()) {
            small.offer(num);
            smallSize++;
        } else {
            large.offer(num);
            largeSize++;
        }
        rebalance();
    }

    private void erase(int num) {
        delayed.put(num, delayed.getOrDefault(num, 0) + 1);
        if (!small.isEmpty() && num <= small.peek()) {
            smallSize--;
            if (num == small.peek()) {
                prune(small);
            }
        } else {
            largeSize--;
            if (!large.isEmpty() && num == large.peek()) {
                prune(large);
            }
        }
        rebalance();
    }

    private void prune(PriorityQueue<Integer> heap) {
        while (!heap.isEmpty()) {
            int top = heap.peek();
            Integer count = delayed.get(top);
            if (count == null || count == 0) {
                break;
            }
            if (count == 1) {
                delayed.remove(top);
            } else {
                delayed.put(top, count - 1);
            }
            heap.poll();
        }
    }

    private void rebalance() {
        if (smallSize > largeSize + 1) {
            large.offer(small.poll());
            smallSize--;
            largeSize++;
            prune(small);
        } else if (smallSize < largeSize) {
            small.offer(large.poll());
            largeSize--;
            smallSize++;
            prune(large);
        }
    }

    private double getMedian() {
        prune(small);
        prune(large);
        if (k % 2 == 1) {
            return (double) small.peek();
        }
        return ((long) small.peek() + (long) large.peek()) / 2.0;
    }
}