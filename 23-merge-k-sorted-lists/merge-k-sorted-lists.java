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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0)
            return null;
        if(lists.length==1)
            return lists[0];
        ListNode ans = f(lists[0],lists[1]);
        for(int i = 2;i<lists.length;i++)
            ans = f(ans,lists[i]);
        return ans;
    }
    public ListNode f(ListNode l1,ListNode l2){
        if(l1==null)
            return l2;
        if(l2==null)
            return l1;
        ListNode head;
        ListNode temp;
        if(l1.val>l2.val){
            head = l2;
            temp = head;
            l2 = l2.next;
        }
        else{
            head = l1;
            temp = head;
            l1 = l1.next;
        }
        while(l1!=null && l2!=null){
            if(l1.val>l2.val){
                temp.next = l2;
                temp = temp.next;
                l2 = l2.next;
            }
            else{
                temp.next = l1;
                temp = temp.next;
                l1 = l1.next;
            }
        }
        if(l1==null)
            temp.next = l2;
        if(l2==null)
            temp.next = l1;
        return head;
    }
}