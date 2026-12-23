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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
         ListNode i=l1,j=l2,dummy=new ListNode(0),curr=dummy;
         int carry=0;
         while(i!=null || j!=null || carry!=0){
            int a=(i!=null)?i.val:0;
            int b=(j!=null)?j.val:0;
            int sum=a+b+carry;
            curr.next=new ListNode(sum%10);
            carry=sum/10;
            curr=curr.next;
            if(i!=null)i=i.next;
            if(j!=null)j=j.next;
         }
         return dummy.next;
    }
}
