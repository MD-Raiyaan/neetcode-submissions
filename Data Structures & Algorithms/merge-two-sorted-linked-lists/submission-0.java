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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy=new ListNode();
        ListNode curr=dummy,i=list1,j=list2;
        while(i!=null && j!=null){
            if(i.val<=j.val){
                curr.next=i;
                curr=i;
                i=i.next;
            }else{
                curr.next=j;
                curr=j;
                j=j.next;
            }
        }

        if(i!=null){
            curr.next=i;
        }
        if(j!=null){
            curr.next=j;
        }

        return dummy.next;
    }
}