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
    private ListNode reverse(ListNode head){
        ListNode prev=null,curr=head,temp;
        while(curr!=null){
            temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        return prev;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode groupPrev=dummy;
        while(true){
            ListNode kth=groupPrev;
            for(int i=0;i<k && kth!=null;i++){
               kth=kth.next;
            }
            if(kth==null)break;
            ListNode groupNext=kth.next;
            kth.next=null;
            ListNode start=groupPrev.next;
            groupPrev.next=reverse(start);
            start.next=groupNext;
            groupPrev=start;
        }
        return dummy.next;
    }
}
