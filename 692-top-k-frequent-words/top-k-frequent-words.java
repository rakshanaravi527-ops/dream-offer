
import java.util.*;

class Solution {
    public List<String> topKFrequent(String[] words, int k) {

        // Count frequency of each word
        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        // Create Max Heap with custom comparator
        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> {

            if (map.get(a).equals(map.get(b))) {
                return a.compareTo(b);
            }

            return map.get(b) - map.get(a);
        });

        // Add unique words to heap
        pq.addAll(map.keySet());

        // Get top k frequent words
        List<String> result = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            result.add(pq.poll());
        }

        return result;
    }
}
