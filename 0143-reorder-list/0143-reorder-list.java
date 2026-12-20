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
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode hs=reverse(slow);
        ListNode hf=head;
        while(hf!=null && hs!=null){
            while(hf != null && hs != null){

                ListNode temp1 = hf.next;
                ListNode temp2 = hs.next;

                hf.next = hs;
                hs.next = temp1;

                hf = temp1;
                hs = temp2;
            }
        }
        if(hf!=null){
            hf.next=null;
        }

    }
    public ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode next=null;
        ListNode current=head;
        while(current!=null){
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
            
        }
        return prev;
    }
}