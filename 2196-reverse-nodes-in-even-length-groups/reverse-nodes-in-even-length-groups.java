
class Solution {
    public ListNode reverseEvenLengthGroups(ListNode head) {

        ListNode curr = head;
        ListNode prevGroup = null;

        int groupSize = 1;

        while (curr != null) {

            ListNode groupStart = curr;
            int count = 0;

            // Count nodes in current group
            while (count < groupSize && curr != null) {
                curr = curr.next;
                count++;
            }

            // Reverse if group length is even
            if (count % 2 == 0) {

                ListNode prev = curr;
                ListNode node = groupStart;

                for (int i = 0; i < count; i++) {
                    ListNode next = node.next;
                    node.next = prev;
                    prev = node;
                    node = next;
                }

                if (prevGroup == null) {
                    head = prev;
                } else {
                    prevGroup.next = prev;
                }

                prevGroup = groupStart;

            } else {
                prevGroup = groupStart;

                for (int i = 1; i < count; i++) {
                    prevGroup = prevGroup.next;
                }
            }

            groupSize++;
        }

        return head;
    }
}
