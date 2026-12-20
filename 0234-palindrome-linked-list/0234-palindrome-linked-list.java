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
    public boolean isPalindrome(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode mid=slow;
        ListNode secHead=reverse(mid);
        ListNode revHead=secHead;
        while(head!=null && secHead!=null){
            if(head.val!=secHead.val){
                break;
            }
            head=head.next;
            secHead=secHead.next;
        }
        reverse(revHead);
        if(head==null || secHead==null){
            return true;
        }
        return false;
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
// class Solution {
//     public boolean isPalindrome(ListNode head) {
//         //if (head==null) return false;
//         ListNode newHead=new ListNode(head.val);
//         ListNode currOld=head.next;
//         ListNode currNew=newHead;
//         while(currOld!=null){
//             currNew.next=new ListNode(currOld.val);
//             currOld=currOld.next;
//             currNew=currNew.next;
//         }
        
//         ListNode prev=null;
//         ListNode current=head;
//         while (current!=null){
//             ListNode next=current.next;
//             current.next=prev;
//             prev=current;
//             current=next;
//         }

//         ListNode p1=prev;
//         ListNode p2=newHead;
//         while(p1!=null){
//             if (p1.val!=p2.val) return false;
//             p1=p1.next;
//             p2=p2.next;
//         }
//         return true;
//     }
// }