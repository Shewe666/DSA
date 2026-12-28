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
        int length =0;
        ListNode curr = head;
        while(curr!=null){
            curr= curr.next ; 
            length ++;
        }
        curr = head;
        int pos = length/2; //middle element 
        for( int i =0;i<pos;i++){
            curr = curr.next;
        }

        return curr;
    }
}