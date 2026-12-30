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
         ListNode slow=head;
        ListNode fast=head;
        ListNode tem=head;
        int cnt=0;
        while(tem!=null)
        {
            cnt++;
            tem=tem.next;
        }
        int [] arr=new int [cnt];
        int i=0;
        while(slow.next!=null)
        {
            fast=slow.next;
            while(fast!=null)
            {
                if(slow.val<fast.val)
                {
                   arr[i]=fast.val;
                   break;
                }
                fast=fast.next;
            }
            i++;
            slow=slow.next;
        }
        return arr;
    }
}