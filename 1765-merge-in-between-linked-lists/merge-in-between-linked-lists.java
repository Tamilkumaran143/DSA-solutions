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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode temp=list1;
        for(int i=1;i<a;i++)
        {
            temp=temp.next;
        }
        ListNode first=temp;
        for(int i=0;i<=b-a+1;i++)
        {
            temp=temp.next;
        }
        

        ListNode cur=list2;
        while(cur.next!=null)
        {
            cur=cur.next;
        }
        cur.next=temp;
        first.next=list2;
        return list1;

    }
}