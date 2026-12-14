import java.util.*;

class Solution {
    private final Map<List<Integer>, Integer> memo = new HashMap<>();

    public int shoppingOffers(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        int n = price.size();
        List<List<Integer>> filteredSpecial = new ArrayList<>();

        for (List<Integer> offer : special) {
            int itemCount = 0;
            int regularCost = 0;
            for (int j = 0; j < n; j++) {
                int count = offer.get(j);
                itemCount += count;
                regularCost += count * price.get(j);
            }
            if (itemCount > 0 && offer.get(n) < regularCost) {
                filteredSpecial.add(offer);
            }
        }

        return dfs(price, filteredSpecial, needs);
    }

    private int dfs(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        if (memo.containsKey(needs)) {
            return memo.get(needs);
        }

        int n = price.size();
        int minCost = 0;
        for (int j = 0; j < n; j++) {
            minCost += needs.get(j) * price.get(j);
        }

        for (List<Integer> offer : special) {
            List<Integer> nextNeeds = new ArrayList<>(n);
            boolean canApply = true;

            for (int j = 0; j < n; j++) {
                int remaining = needs.get(j) - offer.get(j);
                if (remaining < 0) {
                    canApply = false;
                    break;
                }
                nextNeeds.add(remaining);
            }

            if (canApply) {
                int offerPrice = offer.get(n);
                minCost = Math.min(minCost, offerPrice + dfs(price, special, nextNeeds));
            }
        }

        memo.put(needs, minCost);
        return minCost;
    }
}