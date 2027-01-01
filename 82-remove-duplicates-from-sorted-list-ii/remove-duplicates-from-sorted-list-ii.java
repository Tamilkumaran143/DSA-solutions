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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy=new ListNode(-1);
        dummy.next=head;
        ListNode temp=dummy;
        while(temp!=null)
        {
            int c=0;
            while(temp.next!=null&&temp.next.next!=null&&temp.next.val==temp.next.next.val)
            {
                temp.next=temp.next.next;
                c++;
            }
            {

            }
            if(c==0) temp=temp.next;
            else temp.next=temp.next.next;
        }
        return dummy.next;

        
    }
}