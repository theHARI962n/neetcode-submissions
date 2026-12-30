/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */


class Solution {

    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode groupPrev = dummy;

        while (true) {

            // Step 1: Find the kth node
            ListNode kth = getKth(groupPrev, k);

            // Not enough nodes remaining
            if (kth == null) {
                break;
            }

            // Step 2: Save the next group
            ListNode groupNext = kth.next;

            // Step 3: Initialize reversal pointers
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;

            // Step 4: Reverse the current group
            while (curr != groupNext) {

                ListNode temp = curr.next;

                curr.next = prev;

                prev = curr;

                curr = temp;
            }

            // Step 5: Reconnect the reversed group
            ListNode temp = groupPrev.next;

            groupPrev.next = kth;

            // Step 6: Move to the next group
            groupPrev = temp;
        }

        return dummy.next;
    }

    private ListNode getKth(ListNode curr, int k) {

        while (curr != null && k > 0) {

            curr = curr.next;
            k--;
        }

        return curr;
    }
}
