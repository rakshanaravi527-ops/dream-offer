class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                continue;
            }

            boolean isForward = nums[i] > 0;
            int slow = i;
            int fast = i;

            while (true) {
                slow = getNextIndex(nums, slow, isForward);
                if (slow == -1) {
                    break;
                }

                fast = getNextIndex(nums, fast, isForward);
                if (fast == -1) {
                    break;
                }

                fast = getNextIndex(nums, fast, isForward);
                if (fast == -1) {
                    break;
                }

                if (slow == fast) {
                    // Check for single-element cycle (length k == 1)
                    if (slow == getNextIndex(nums, slow, isForward)) {
                        break;
                    }
                    return true;
                }
            }

            // Mark all nodes along this directional path as 0 (dead end)
            int curr = i;
            while (nums[curr] != 0 && (nums[curr] > 0) == isForward) {
                int next = ((curr + nums[curr]) % n + n) % n;
                nums[curr] = 0;
                curr = next;
            }
        }

        return false;
    }

    private int getNextIndex(int[] nums, int currentIndex, boolean isForward) {
        if (nums[currentIndex] == 0) {
            return -1;
        }
        boolean currentDirection = nums[currentIndex] > 0;
        if (currentDirection != isForward) {
            return -1;
        }

        int n = nums.length;
        int nextIndex = ((currentIndex + nums[currentIndex]) % n + n) % n;

        // Self-loop of length 1 is invalid
        if (nextIndex == currentIndex) {
            return -1;
        }

        return nextIndex;
    }
}