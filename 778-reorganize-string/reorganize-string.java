
class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a, b) -> freq[b - 'a'] - freq[a - 'a']
        );

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (freq[ch - 'a'] > (s.length() + 1) / 2) {
                return "";
            }

            if (freq[ch - 'a'] > 0) {
                pq.offer(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        while (pq.size() >= 2) {
            char a = pq.poll();
            char b = pq.poll();

            ans.append(a);
            ans.append(b);

            freq[a - 'a']--;
            freq[b - 'a']--;

            if (freq[a - 'a'] > 0) {
                pq.offer(a);
            }

            if (freq[b - 'a'] > 0) {
                pq.offer(b);
            }
        }

        if (!pq.isEmpty()) {
            ans.append(pq.poll());
        }

        return ans.toString();
    }
}
