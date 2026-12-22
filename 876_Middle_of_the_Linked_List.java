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
    public ListNode middleNode(ListNode head) {

    ListNode temp;
    temp=head;
    int n=0, mid=0, len=0;

    while(temp!=null){
        len++;
        temp=temp.next;
    }
    
    mid=(len/2)+1;

    for(int i=1; i<mid; i++){

        head=head.next;
    }

    return head;

    }
}
