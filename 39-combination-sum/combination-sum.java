import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remaining, int idx, List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (remaining < 0 || idx == candidates.length) {
            return;
        }

        // Choose candidates[idx] again
        current.add(candidates[idx]);
        backtrack(candidates, remaining - candidates[idx], idx, current, result);
        current.remove(current.size() - 1);

        // Move to the next candidate
        backtrack(candidates, remaining, idx + 1, current, result);
    }
}