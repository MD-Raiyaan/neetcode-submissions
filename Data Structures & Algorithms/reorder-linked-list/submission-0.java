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
    public void reorderList(ListNode head) {
        ListNode curr=head,next,temp,prev;
        while(curr!=null){
            next=curr.next;
            temp=curr;
            prev=curr;
            while(temp.next!=null){
                prev=temp;
                temp=temp.next;
            }
            curr.next=temp;
            if(temp!=next){
              temp.next=next;
              prev.next=null;
            }
            curr=next;
        }
    }
}
