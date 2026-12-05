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
    public int[] nextLargerNodes(ListNode head) {
        ListNode d1 = head;
        int n = 0;
        while(d1 != null)
        {
            n++;
            d1 = d1.next;
        }
        int[] res = new int[n];
        int i = 0;
        ListNode dmy = head;
        while(dmy != null)
        {
            ListNode d = dmy.next;
            int num = 0;
            while(d != null)
            {
                if(d.val > dmy.val)
                {
                    num = d.val;
                    break;
                }
                d = d.next;
            }
            res[i++] = num;
            dmy = dmy.next;
        }
        return res;
    }
}