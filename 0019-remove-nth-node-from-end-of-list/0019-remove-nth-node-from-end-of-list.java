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
    public ListNode removeNthFromEnd(ListNode head, int n){
        ListNode current=head;
        int count=0;
        if(head==null){
            return null;
        }
        while(current!=null){
            count++;
            current=current.next;
        }
        int steps=count-n;
        ListNode temp=head;
        
        if(steps==0){
            return head.next;
        }
        for(int i=1;i<steps;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        
        
        return head;       
    }
}

// class Solution {
//     public ListNode removeNthFromEnd(ListNode head, int n) {
//         ListNode temp=head;
//         int count=0;
//         while (temp!=null){
//             count++;
//             temp=temp.next;
//         }

//         int steps=count-n;
//         if (steps==0){
//             return head.next;
//         }
//         temp=head;
        
//         for(int i=1;i<steps;i++){
//             temp=temp.next;
//         }
//         if (temp.next!=null){
//             temp.next=temp.next.next;
//         }
//         return head;
//     }
// }