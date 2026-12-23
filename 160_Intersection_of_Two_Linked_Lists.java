/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode temp1, temp2;
        temp1=headA;
        temp2=headB;

        int h1=0, h2=0;

        while(temp1!=null){
            h1++;
            temp1=temp1.next;
        }

        while(temp2!=null){
            h2++;
            temp2=temp2.next;
        }

        temp1=headA;
        temp2=headB;

        if(h1>h2){
            for(int i=0; i<(h1-h2); i++){

                temp1=temp1.next;
            }
        }

            else{
                for(int i=0; i<(h2-h1); i++){

                    temp2=temp2.next;
                }

            }

            while(temp1!=null && temp2!=null){

                if(temp1.val==temp2.val){
                    if(temp1==temp2){
                        break;
                    }
                }

                temp1=temp1.next;
                temp2=temp2.next;
            }


        return temp1;
 
    }
}