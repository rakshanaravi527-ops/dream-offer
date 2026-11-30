
class Solution {
    public ListNode modifiedList(int[] nums, ListNode head) {

        HashSet<Integer> set = new HashSet<>();

        // Store nums in HashSet
        for (int num : nums) {
            set.add(num);
        }

        // Dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode curr = dummy;

        // Traverse linked list
        while (curr.next != null) {

            if (set.contains(curr.next.val)) {
                curr.next = curr.next.next;
            } 
            else {
                curr = curr.next;
            }
        }

        return dummy.next;
    }
}
