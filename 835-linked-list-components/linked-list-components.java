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
    public int numComponents(ListNode head, int[] nums) {
        HashSet<Integer> h = new HashSet<>();
        for(int n : nums)
        {
            h.add(n);
        }
        int c = 0;
        while(head != null)
        {
            if(h.contains(head.val) && (head.next == null || !h.contains(head.next.val)))
                c++;
            head = head.next;
        }
        return c;
    }
}