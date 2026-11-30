
class Solution {
    public ListNode removeNodes(ListNode head) {

        // Step 1: Reverse the linked list
        head = reverse(head);

        int max = 0;
        ListNode curr = head;
        ListNode prev = null;

        // Step 2: Remove smaller nodes
        while (curr != null) {

            if (curr.val < max) {
                prev.next = curr.next;
            } 
            else {
                max = curr.val;
                prev = curr;
            }

            curr = curr.next;
        }

        // Step 3: Reverse again
        return reverse(head);
    }

    // Function to reverse linked list
    public ListNode reverse(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}
