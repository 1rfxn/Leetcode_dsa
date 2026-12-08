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
    public ListNode mergeNodes(ListNode head) {
        ListNode res = new ListNode();
        ListNode dmy = res;
        int c = 0;
        while(head != null)
        {
            if(head.val == 0)
            {
                dmy.next = new ListNode(c);
                dmy = dmy.next;
                c = 0;
            }
            else
            {
                c += head.val;
            }
            head = head.next;
        }
        return res.next.next;
    }
}