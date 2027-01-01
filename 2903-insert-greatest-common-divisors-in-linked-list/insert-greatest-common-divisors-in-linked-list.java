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
    public int gcd(int a,int b)
    {
        while(b!=0)
        {
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode temp1=head;
        ListNode temp2=temp1.next;
      while(temp2!=null)
      {
        int val=gcd(temp1.val,temp2.val);
         temp1.next=new ListNode(val);
         temp1.next.next=temp2;
         temp1=temp2;
         temp2=temp1.next;
      }
      return head;
    }

}