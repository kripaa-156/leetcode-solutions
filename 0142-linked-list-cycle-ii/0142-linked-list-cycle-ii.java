/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
*/
public class Solution {
    public ListNode detectCycle(ListNode head){
        int length=0;
        if(head==null || head.next==null || head.next.next==null){
            return null;
        }
        ListNode s=head;
        ListNode f=head;
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(slow==fast){
                ListNode temp=slow;
                do{
                    temp=temp.next;
                    length++;
                }while(temp!=slow);
                break;
            }
        }
        if(length==0){
            return null;
        }
        for(int i=0;i<length;i++){
            s=s.next;
        }
        while(f!=s){
            s=s.next;
            f=f.next;
        }

        return s;
    }
}
// public class Solution {
//     public ListNode detectCycle(ListNode head) {
//         if (head == null || head.next == null) return null;

//         ListNode slow = head;
//         ListNode fast = head;

//         // Step 1: detect cycle
//         while (fast != null && fast.next != null) {
//             slow = slow.next;
//             fast = fast.next.next;

//             if (slow == fast) {
//                 // Step 2: find start of cycle
//                 ListNode entry = head;

//                 while (entry != slow) {
//                     entry = entry.next;
//                     slow = slow.next;
//                 }

//                 return entry;
//             }
//         }

//         return null;
//     }
// }